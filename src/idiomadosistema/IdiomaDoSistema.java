/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package idiomadosistema;

import java.util.Currency;
import java.util.Locale;

/**
 *
 * @author danie
 */
public class IdiomaDoSistema {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Locale locale = Locale.getDefault();
        String idioma = locale.getDisplayLanguage();
        String pais = locale.getDisplayCountry();
        
        Currency currency = Currency.getInstance(locale);
        String moeda = currency.getDisplayName();
        String simbolo = currency.getSymbol();
        
        System.out.println("O seu sistema está em: " + idioma + "("+pais+")" + " Moeda: " + moeda + " Símbolo: " + simbolo);
        
    }
    
}
