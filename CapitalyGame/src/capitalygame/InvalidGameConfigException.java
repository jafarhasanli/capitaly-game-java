/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Exception.java to edit this template
 */
package capitalygame;

/**
 *
 * @author Totu-vostro-5640
 */
public class InvalidGameConfigException extends Exception {

    public InvalidGameConfigException() {
    }

    /**
     * 
     * @param msg 
     */
    public InvalidGameConfigException(String msg) {
        super(msg);
    }
}
