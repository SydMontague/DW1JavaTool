package de.phoenixstaffel.tmdviewer.tmd;

import static org.lwjgl.opengl.GL11.GL_LINES;
import static org.lwjgl.opengl.GL11.GL_QUAD_STRIP;
import static org.lwjgl.opengl.GL11.GL_TRIANGLE_STRIP;
import static org.lwjgl.opengl.GL11.glBegin;
import static org.lwjgl.opengl.GL11.glEnd;

import java.io.IOException;

/*-
 * flag
 * 0 - enable light source calculation
 *  0 = store normals
 *  1 = don't store normals
 * 
 * 1 - one or two faced primitive
 * 
 * 2 - one color for everything or one per vertex
 *  0 = store 1 color value 
 *  1 = store 1 color value per vertex
 * 
 * mode
 * 0 - disable lighting calculation
 * 
 * 1 - enable semitranslucent rendering (solid instead)
 * 
 * 2 - enable textures
 *  0 - no UV coordinates stored, no texture
 *  1 - one UV coordinate (2 bytes) stored per vertex, textures
 * 
 * 3 - TRIANGLE (0) or POLYGON (1)
 *  0 = 3 Vertices
 *  1 = 4 Vertices
 * 
 * 4 - FLAT SHADING (0) or GOURAUD SHADING (1)
 *  0 = store 1 normal
 *  1 = store 1 normal per vertex
 * 
 * 5-7 - 0b100 POLY, 0b010 LINE, 0b001 SPRITE
 */
public class TMDPrimitivePacket {
    private static final int LIGHT_SOURCE_MASK = 0b00000001;
    private static final int TWO_FACE_MASK = 0b00000010;
    private static final int GRADIENT_PIGMENT_MASK = 0b00000100;
    
    private static final int LIGHT_CALC_MASK = 0b00000001;
    private static final int SEMITRANSLUCENT_MASK = 0b00000010;
    private static final int ENABLE_TEXTURE_MASK = 0b00000100;
    private static final int QUAD_MASK = 0b00001000;
    private static final int GOURAUD_SHADING_MASK = 0b00010000;
    private static final int MODE_MASK = 0b11100000;
        
    private TMDPrimitive primitive;
    
    private TMDUV uvs[];
    private short cba = 0;
    private short tsb = 0;
    
    private TMDColor colors[];
    private short normals[];
    private short vertices[];
    
    public TMDPrimitivePacket(TMDFile parent, TMDPrimitive primitive) throws IOException {
        this.primitive = primitive;
        
        this.uvs = new TMDUV[getUVCount()];
        this.colors = new TMDColor[getColorCount()];
        this.normals = new short[getNormalCount()];
        this.vertices = new short[getVertexCount()];
        
        int ilen = 0;
        
        for (int i = 0; i < getUVCount(); i++) {
            uvs[i] = new TMDUV((short) (parent.readByte() & 0xFF), (short) (parent.readByte() & 0xFF));
            ilen += 2;
            switch (i) {
                case 0:
                    cba = parent.readShort();
                    ilen += 2;
                    break;
                case 1:
                    tsb = parent.readShort();
                    ilen += 2;
                    break;
                case 2:
                case 3:
                    if (getUVCount() >= 3) {
                        parent.readShort();
                        ilen += 2;
                    }
            }
        }
        
        for (int i = 0; i < getColorCount(); i++) {
            colors[i] = new TMDColor(parent);
            ilen += 4;
        }
        
        // read padding ints
        for (int j = 0; j < primitive.getIlen() - (ilen / 4) - Math.ceil((getNormalCount() * 2 + getVertexCount() * 2) / 4f); j++) {
            parent.readInt();
        }
        
        int lenght = 0;
        
        for (int i = 0; i < getVertexCount(); i++) {
            
            if (i < getNormalCount()) {
                normals[i] = parent.readShort();
                lenght += 2;
            }
            
            vertices[i] = parent.readShort();
            lenght += 2;
        }
        
        for (int i = 0; i < lenght % 4; i++) {
            parent.readByte();
        }
    }
    
    public boolean isLightSourceCalculationEnabled() {
        return (primitive.getFlag() & LIGHT_SOURCE_MASK) == 0;
    }
    
    public boolean isTwoFaced() {
        return (primitive.getFlag() & TWO_FACE_MASK) != 0;
    }
    
    public boolean isGradientPigment() {
        return (primitive.getFlag() & GRADIENT_PIGMENT_MASK) != 0;
    }
    
    public boolean isLightCalculationEnabled() {
        return (primitive.getMode() & LIGHT_CALC_MASK) == 0;
    }
    
    public boolean isSemutranslucent() {
        return (primitive.getMode() & SEMITRANSLUCENT_MASK) != 0;
    }
    
    public boolean isTexturesEnabled() {
        return (primitive.getMode() & ENABLE_TEXTURE_MASK) != 0;
    }
    
    public boolean isQuad() {
        return (primitive.getMode() & QUAD_MASK) != 0;
    }
    
    public boolean isGouraudShading() {
        return (primitive.getMode() & GOURAUD_SHADING_MASK) != 0;
    }
    
    public DrawingMode getDrawingMode() {
        switch (primitive.getMode() & MODE_MASK) {
            case 0b00100000:
                return isQuad() ? DrawingMode.QUAD : DrawingMode.TRIANGLE;
            case 0b01000000:
                return DrawingMode.LINE;
            default:
                throw new IllegalArgumentException("Sprite Mode used, don't know what to do!");
        }
    }
    
    public void render() {
       
        glBegin(getDrawingMode().getMode());
        
        for (int i = 0; i < getVertexCount(); i++) {
            getNormal(i).render();
            getColor(i).render();
            getUV(i).render();
            getVertex(i).render();
        }
        
        if (isTwoFaced())
            for (int i = getVertexCount(); i > 0; i--) {
                getNormal(i).render();
                getColor(i).render();
                getUV(i).render();
                getVertex(i).render();
            }
        
        glEnd();
    }
    
    public TMDNormal getNormal(int normalIndex) {
        if (normalIndex >= getNormalCount())
            return TMDNormal.EMPTY_NORMAL;
        
        return primitive.getObj().getNormal(normals[normalIndex]);
    }
    
    public int getNormalId(int normalIndex) {
        if(normalIndex >= normals.length)
            return -1;
        
        return normals[normalIndex];
    }
    
    public TMDVertex getVertex(int i) {
        return primitive.getObj().getVertex(vertices[i]);
    }
    
    public int getVertexId(int vertexIndex) {
        if(vertexIndex >= vertices.length)
            return -1;
        
        return vertices[vertexIndex];
    }
    
    public TMDColor getColor(int colorIndex) {
        if (colorIndex >= getColorCount())
            return TMDColor.EMPTY_COLOR;
        
        return colors[colorIndex];
    }
    
    public TMDUV getUV(int uvIndex) {
        if (uvIndex >= getUVCount())
            return TMDUV.EMTPY_UV;
        
        return uvs[uvIndex];
    }
    
    public int getUVCount() {
        return isTexturesEnabled() ? getVertexCount() : 0;
    }
    
    public int getVertexCount() {
        switch (getDrawingMode()) {
            case LINE:
                return 2;
            case TRIANGLE:
                return 3;
            case QUAD:
                return 4;
            default:
                return 0;
        }
    }
    
    public int getNormalCount() {
        if (!isLightCalculationEnabled() || !isLightSourceCalculationEnabled())
            return 0;
        
        if (isGouraudShading())
            return getVertexCount();
        
        return 1;
    }
    
    public int getColorCount() {
        if (isGradientPigment())
            return getVertexCount();
        
        if (!isLightCalculationEnabled() && !isLightSourceCalculationEnabled())
            return isGouraudShading() ? getVertexCount() : 1;
        
        return 0;
    }
}

enum DrawingMode {
    LINE(GL_LINES),
    TRIANGLE(GL_TRIANGLE_STRIP),
    QUAD(GL_QUAD_STRIP);
    
    private int mode;
    
    private DrawingMode(int mode) {
        this.mode = mode;
    }
    
    public int getMode() {
        return mode;
    }
}
