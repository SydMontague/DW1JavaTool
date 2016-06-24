package de.phoenixstaffel.tmdviewer;

import static org.lwjgl.glfw.GLFW.*;
import static org.lwjgl.opengl.GL11.*;

import java.io.File;
import java.io.IOException;

import org.lwjgl.Sys;
import org.lwjgl.glfw.GLFWErrorCallback;
import org.lwjgl.glfw.GLFWKeyCallback;
import org.lwjgl.opengl.GL;
import org.lwjgl.opengl.GL11;

import de.phoenixstaffel.tmdviewer.mmd.MMDFile;
import de.phoenixstaffel.tmdviewer.tim.TIMFile;
import de.phoenixstaffel.tmdviewer.tmd.TMDFile;

public class TMDViewer {
    public static float IMAGE_SIZE_X = 256f;
    public static float IMAGE_SIZE_Y = 64f;
    public static final int PALETTE = 0;
    public static final float SCALE = 500f;
    
    private GLFWErrorCallback errorCallback;
    private GLFWKeyCallback keyCallback;
    
    private long window;
    private TMDFile model;
    
    File[] files = new File("models").listFiles();
    int i = 6;
    
    public static void main(String[] args) {
        new TMDViewer().run();
    }
    
    public void run() {
        try {
            init();
            loop();
        }
        catch (IOException e) {
            e.printStackTrace();
        }
        
        glfwDestroyWindow(window);
        keyCallback.release();
        glfwTerminate();
        errorCallback.release();
    }
    
    private void loop() throws IOException {
        GL.createCapabilities();
        
        glEnable(GL_TEXTURE_2D);
        glFrontFace(GL_CW);
        glEnable(GL_CULL_FACE);
        
        glShadeModel(GL_SMOOTH);
        
        setActiveTexture(new File("./output/DIGI2.TIM"));
        setActiveModel(files[i]);
        
        glRotatef(180f, 1, 0, 0);
        while (glfwWindowShouldClose(window) == GL_FALSE) {
            glClear(GL_COLOR_BUFFER_BIT | GL_DEPTH_BUFFER_BIT);
            
            glRotatef(1f, 1, -0f, 0);
            glColor3f(1, 1, 1);
            model.render();
            
            glfwSwapBuffers(window);
            
            glfwPollEvents();
        }
    }
    
    public void setActiveModel(File file) throws IOException {
        if (file.getName().endsWith(".MMD")) // TODO nicer
            model = new MMDFile(file).getModel();
        else
            model = new TMDFile(file);
    }
    
    private void setActiveTexture(TIMFile image) {

        int texture = glGenTextures();
        glBindTexture(GL_TEXTURE_2D, texture);
        
        glTexImage2D(GL_TEXTURE_2D, 0, GL_RGBA, image.getWidth(), image.getHeight(), 0, GL_RGBA, GL_UNSIGNED_BYTE, image.getImageData(PALETTE));
        
        glTexParameteri(GL_TEXTURE_2D, GL_TEXTURE_MIN_FILTER, GL_NEAREST); // Linear Filtering
        glTexParameteri(GL_TEXTURE_2D, GL_TEXTURE_MAG_FILTER, GL_NEAREST); // Linear Filtering
        
        // TODO DIRTY
        IMAGE_SIZE_X = image.getWidth();
        IMAGE_SIZE_Y = image.getHeight();
    }
    
    private void setActiveTexture(File file) throws IOException {
        TIMFile image = new TIMFile(file);
        setActiveTexture(image);
    }
    
    private void init() {
        System.out.println("LWJGL Version " + Sys.getVersion() + " is working.");
        
        glfwSetErrorCallback(errorCallback = GLFWErrorCallback.createPrint(System.err));
        
        if (glfwInit() != GL11.GL_TRUE)
            throw new IllegalStateException("Unable to initialize GLFW");
        
        glfwWindowHint(GLFW_VISIBLE, GL_TRUE);
        
        window = glfwCreateWindow(500, 500, "TMD Viewer by Syd Montague", 0, 0);
        
        glfwSetKeyCallback(window, keyCallback = new GLFWKeyCallback() {
            @Override
            public void invoke(long win, int key, int scancode, int action, int mods) {
                if (key == GLFW_KEY_ESCAPE && action == GLFW_RELEASE)
                    glfwSetWindowShouldClose(win, GL_TRUE);
                
                if (key == GLFW_KEY_SPACE && action == GLFW_RELEASE) {
                    if (++i >= files.length)
                        i = 0;
                    
                    System.out.println("Loading " + files[i].getName());
                    try {
                        setActiveModel(files[i]);
                    }
                    catch (IOException e) {
                        e.printStackTrace();
                    }
                }
            }
        });
        
        glfwMakeContextCurrent(window);
        glfwSwapInterval(1);
    }
}
