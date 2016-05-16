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
}
