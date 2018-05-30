package de.phoenixstaffel.tmdviewer.tmd;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class TMDObject {
    public static final int SIZE = 28;
    
    private int vertexPointer;
    private int numVertices;
    private int normalPointer;
    private int numNormals;
    private int primitivePointer;
    private int numPrimitives;
    private int scale;
    
    private List<TMDVertex> vertices = new ArrayList<>();
    private List<TMDNormal> normals = new ArrayList<>();
    private List<TMDPrimitive> primitives = new ArrayList<>();
    
    public TMDObject(TMDFile parent, long start) throws IOException {
        parent.getChannel().position(start);
        
        vertexPointer = parent.readInt() + TMDFile.TMD_HEADER_SIZE + parent.getOffset();
        numVertices = parent.readInt();
        normalPointer = parent.readInt() + TMDFile.TMD_HEADER_SIZE + parent.getOffset();
        numNormals = parent.readInt();
        primitivePointer = parent.readInt() + TMDFile.TMD_HEADER_SIZE + parent.getOffset();
        numPrimitives = parent.readInt();
        scale = parent.readInt();
        
        parent.getChannel().position(vertexPointer);
        for (int i = 0; i < numVertices; i++) {
            vertices.add(new TMDVertex(parent));
        }
        
        parent.getChannel().position(normalPointer);
        for (int i = 0; i < numNormals; i++) {
            normals.add(new TMDNormal(parent));
        }
        
        parent.getChannel().position(primitivePointer);
        for (int i = 0; i < numPrimitives; i++) {
            primitives.add(new TMDPrimitive(parent, this));
        }
    }
    
    public void render() {
        for (TMDPrimitive primitive : primitives) {
            primitive.render();
        }
    }
    
    @Override
    public String toString() {
        return "VP: " + vertexPointer + " #V: " + numVertices + "\n" + "NP: " + normalPointer + " #N: " + numNormals + "\n" + "PP: " + primitivePointer + " #P: " + numPrimitives + "\n" + "scale: " + scale;
    }
    
    public TMDNormal getNormal(short normal) {
        if(normal >= normals.size()) //TODO Tanemon.MMD crashes without, why?
            return TMDNormal.EMPTY_NORMAL;
        
        return normals.get(normal);
    }
    
    public TMDVertex getVertex(short vertex) {
        return vertices.get(vertex);
    }
    
    public int getSize() {
        int size = SIZE;
        
        size += vertices.size() * TMDVertex.SIZE;
        size += normals.size() * TMDNormal.SIZE;
        
        for (TMDPrimitive prim : primitives)
            size += prim.getSize();
        
        return size;
    }

    public String toObj() {
        StringBuilder builder = new StringBuilder();
        
        for(TMDVertex v : vertices)
            builder.append("v " + v.getX() + " " + v.getY() + " " + v.getZ()).append("\n");
        for(TMDNormal vn : normals)
            builder.append("vn " + vn.getX() + " " + vn.getY() + " " + vn.getZ()).append("\n");
        
        for(TMDPrimitive prim : primitives) {
            TMDPrimitivePacket packet = prim.getPacket();
            
            for(int i = 0; i < packet.getUVCount(); i++)
                builder.append("vt " + (packet.getUV(i).getU() / 256f) + " " + (packet.getUV(i).getW() / 128f)).append("\n");
        }

        int vtCount = 0;
        for(TMDPrimitive prim : primitives) {
            TMDPrimitivePacket packet = prim.getPacket();
            
            builder.append("f");
            
            for(int j = 0; j < packet.getVertexCount(); j++) {
                int i = j;
                
                //ugh, vertex order
                if(packet.getVertexCount() == 4)
                    if(j == 2)
                        i = 3;
                    else if(j == 3)
                        i = 2;
                
                int vertex = 1 + packet.getVertexId(i);
                int normal = 1 + (i < packet.getNormalCount() ? packet.getNormalId(i) : packet.getNormalId(packet.getNormalCount()));
                int uv = packet.isTexturesEnabled() ? 1 + vtCount++ : -1;
                
                if(uv != -1)
                    builder.append(" " + vertex + "/" + uv + "/" + normal);
                else
                    builder.append(" " + vertex + "//" + normal);
            }
            builder.append("\n");
        }
        
        return builder.toString();
    }
}
