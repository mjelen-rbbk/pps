package sted;

import java.util.regex.Pattern;

/**
 * Die Klasse <code><b>StEdit.java</b></code> enthaelt Hilfsmethoden fuer die
 * Realisierung von typischen Texteditorfunktionen. Grundkonzept dieser Klasse
 * ist die Speicherung eines kommpletten Textes mit mehreren Zeilen in einer
 * Zeichenkette. Die Zeilenwechsel sind durch das Zeichen <code>'/n'</code>
 * kodiert, so dass der Text mit <code>System.out.println(text)</code>
 * ausgegeben werden kann.
 *
 * @author rla, pps
 * @version 1.6 Nur einfache Aufgaben
 */
public class StEdit {

    private StEdit() {
    }
    /* Es gibt keinen Konstruktor */

    /**
     * Konstanten fuer Unicodeumlaute bei Verwendung von unterschiedlichen
     * Zeichenkodierungen
     */
    public static final char _ae_ = '\u00E4';
    public static final char _oe_ = '\u00F6';
    public static final char _ue_ = '\u00FC';
    public static final char _AE_ = '\u00C4';
    public static final char _OE_ = '\u00D6';
    public static final char _UE_ = '\u00DC';
    public static final char _sz_ = '\u00DF';
    public static final char _SZ_ = '\u1E9E';
    /**
     * Trennzeichen fuer Spalten. Muss sich von den anderen Separatorzeichen und
     * dem '.' unterscheiden! Darf kein Steuerzeichen fuer regulaere Ausdruecke
     * von split enthalten!
     */
    public static char columnSeparator = ';';
    /**
     * Trennzeichen fuer Zeilen. Muss sich von den anderen Separatorzeichen und
     * dem '.' unterscheiden! Darf kein Steuerzeichen fuer regulaere Ausdruecke
     * von split enthalten!
     */
    public static char rowSeparator = '\n';

    /**
     * Ersetzt in der Zeichenkette <b>s</b>, ab der Position <b>start</b> die
     * erste Zeichenkette <b>su</b> durch <b>se</b>.<br>
     * <br><b>Anwendungsbeispiel:</b><PRE>
     * ...
     * String s     = "abcabcabc";
     * int    start = 1
     * String su    = "ab";
     * String se    = "AB";
     * String sret  = ersetzen( s, start, su, se);
     * ...</PRE> liefert das Ergebnis <CODE>sret = "abcABcabc"</CODE>.<br><br>
     * Wenn die gesuchte Zeichenkette nicht gefunden wird, den Wert null hat
     * oder andere Parameter unsinnig sind wird s direkt zurueckgegeben.
     *
     * @param s Ausgangszeichenkette
     * @param start Position ab der nach su in s gesucht wird
     * @param su Zeichenkette nach der gesucht wird
     * @param se Zeichenkette die su ersetzen soll
     * @return Zeichenkette in der su durch se ersetzt ist
     */
    public static String ersetzen(String s, int start, String su, String se) {
        if (s == null || su == null || su.isEmpty() || se == null) {
            return s;
        }

        if (start < 0 || start >= s.length()) {
            return s;
        }

        int searchIndex = s.indexOf(su, start);
        if (searchIndex == -1) {
            return s;
        }

        String firstHalf = s.substring(0, searchIndex);
        String secondHalf = s.substring(searchIndex + su.length());

        return firstHalf + se + secondHalf;
    }

    /**
     * Berechnet die Zeilennummer einer Zeichenposition <b>p</b> in der
     * Zeichenkette <b>s</b>.<br>
     * <br><b>Anwendungsbeispiel:</b><PRE>
     * ...
     * // Zeichenposition:    1      |  2          3
     * //          0123456789 01234567890 1234567890123
     * String s = "1. Zeile \n 2. Zeile \n letzte Zeile";
     * int    p = 17
     * int zret = zeilenNummer( s, p);
     * ...</PRE> liefert das Ergebnis <CODE>zret = 2</CODE>.<br><br> Wenn s
     * nicht initialisiert oder p negativ ist, dann soll 0 zurueckgegeben
     * werden.<br> Wenn p ausserhalb von s liegt, dann wird die Nummer der
     * letzten Zeile von s zurueckgegeben.
     *
     * @param s Zeichenkette (Zeilenwechsel mit \n kodiert)
     * @param p Position eines Zeichens in s, dessen Zeilennummer gesucht wird
     * @return Zeilennummer des Zeichens auf Position p
     */
    public static int zeilenNummer(String s, int p) {
        if (s == null || p < 0) {
            return 0;
        }
        
        if (p > s.length()) {
            p = s.length();
        }
        
        String[] zeilen = s.substring(0, Math.min(p, s.length())).split(String.valueOf(rowSeparator), -1);
        return zeilen.length;
        
        /*int zeile = 1;
        
        for (int i = 0; i < p; i++) {
            if (s.charAt(i) == rowSeparator) {
                zeile ++;
            }
        }
        
        return zeile;*/
    }

    /**
     * Berechnet die Spaltennummer einer Zeichenposition <b>p</b> in der
     * Zeichenkette <b>s</b>.<br>      <br><b>Anwendungsbeispiel:</b><PRE>
     * ...
     * // Zeichenposition:    1      |  2          3
     * //          0123456789 01234567890 1234567890123
     * String s = "1. Zeile \n 2. Zeile \n letzte Zeile";
     * int    p = 17
     * int sret = spaltenNummer( s, p);
     * ...</PRE> liefert das Ergebnis <CODE>sret = 7</CODE>.<br><br> Wenn s
     * nicht initialisiert oder p negativ ist, dann soll 0 zurueckgegeben
     * werden.<br> Wenn p ausserhalb von s liegt, dann wird die Nummer der
     * letzten Spalte in der letzten Zeile von s zurueckgegeben.
     *
     * @param s Zeichenkette (Zeilenwechsel mit \n kodiert)
     * @param p Position eines Zeichens in s, dessen Spaltennummer gesucht wird
     * @return Spaltennummer des Zeichens auf Position p
     */
    public static int spaltenNummer(String s, int p) {
        if (s == null || p < 0) {
            return 0;
        }
        
        if (s.isEmpty()) {
            return 1;
        }
        
        if (p > s.length()) {
            p = s.length() - 1;
        }
        
        int pos = s.lastIndexOf(rowSeparator, p - 1);
        return p - pos;
        
        /*
        int row = 1;
        for (int i = 0; i < p; i++) {
            if (s.charAt(i) == rowSeparator) {
                row = 1;
            } else {
                row++;
            }
        }
        
        return row;*/
        
        /* Broken
        String subString = s.substring(p);
        String[] splitStrings = subString.split("\n");
        
        for (int i = 0; i < splitStrings.length; i++) {
            if (splitStrings[i].contains(s)) {
                return i + 1;
            }
        }
        
        return 0;*/
    }

    /**
     * Ersetzt die deutschen Sonderzeichen durch die folgenden
     * Zeichenkombinationen "ae, Ae, oe, Oe, ue, Ue und ss".
     *
     * <br><b>Anwendungsbeispiel:</b><PRE>
     * ...
     * String s = "K&uuml;ster k&ouml;nnen &Auml;nderungen erleben.";
     * String sret = ersetzeSonderzeichen( s);
     * ...</PRE> liefert das Ergebnis
     * <CODE>sret = "Kuester koennen Aenderungen erleben."</CODE>.<br><br> Wenn
     * <b>s</b> nicht initialisiert ist wird null zurueckgegeben. Falls keine
     * Veraenderung noetig ist, wird <b>s</b> unveraendert zurueckgegeben.
     *
     * @return Zeichenkette ohne Sonderzeichen
     * @param s Zeichenkette in der Sonderzeichen ersetzt werden sollen
     */
    public static String ersetzeSonderzeichen(String s) {
        if (s == null) {
            return null;
        }
        
        if (s.isBlank()) {
            return s;
        }
        
        /*StringBuilder sb = new StringBuilder(2 * s.length());
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            switch (c) {
                case _ae_ -> sb.append("ae");
                case _oe_ -> sb.append("oe");
                case _ue_ -> sb.append("ue");
                case _AE_ -> sb.append("AE");
                case _OE_ -> sb.append("OE");
                case _UE_ -> sb.append("UE");
                case _sz_ -> sb.append("ss");
                case _SZ_ -> sb.append("SZ");
                default -> sb.append(c);
            }
        }*/
        
        return s.replaceAll(String.valueOf(_ae_), "ae")
                .replaceAll(String.valueOf(_oe_), "oe")
                .replaceAll(String.valueOf(_ue_), "ue")
                .replaceAll(String.valueOf(_AE_), "Ae")
                .replaceAll(String.valueOf(_OE_), "Oe")
                .replaceAll(String.valueOf(_UE_), "Ue")
                .replaceAll(String.valueOf(_sz_), "ss")
                .replaceAll(String.valueOf(_SZ_), "SZ");
    }

    /**
     * Fuegt am Anfang jeder Zeile einen Kommentar "xxxx: " mit der Zeilennummer
     * xxxx ein.<br> Die Zeilennummer ist immer mindestens vierstellig.
     * <br><b>Anwendungsbeispiel:</b><PRE>
     * ...
     * String s = "1. Zeile \n" +
     *            "2. Zeile \n" +
     *            "letzte Zeile";
     * String sret = nummeriereZeilen( s);
     * ...</PRE> liefert das Ergebnis
     * <PRE>zret =
     *"0001: 1. Zeile \n0002: 2. Zeile \n0003: letzte Zeile" </PRE><br> Wenn
     * <b>s</b> nicht initialisiert ist, dann wird null zurueckgegeben.
     *
     * @param s Zeichenkette (Zeilenwechsel mit \n kodiert)
     * @return Text mit Zeilennummern
     */
    public static String nummeriereZeilen(String s) {
        if (s == null) {
            return null;
        }

        String[] lines = s.split("\n", -1);

        StringBuilder builder = new StringBuilder();
        for (int i = 0; i < lines.length; i++) {
            /*if (i != 0) {
                builder.append("\n");
            }*/

            builder.append(nummer(i + 1))
                   .append(lines[i]);
            
            builder.append("\n");
        }

        builder.deleteCharAt(builder.length() - 1);
        
        return builder.toString();
    }
    
    private static String nummer(int i){
        return String.format("%04d: ", i);
    }

    /**
     * Erkennt das Schluesselwort <b>wort</b> unabhaengig von Gross- oder
     * Kleinschreibung innerhalb der Zeichenkette <b>s</b> und bringt es fuer
     * die Rueckgabezeichenkette in die angegebene Schreibweise.
     * <br><b>Anwendungsbeispiel:</b><PRE>
     * ...
     * String s = "otto ist ein Vorname. OTTO ist ein Firmenname";
     * String w = "Otto";
     * String sret = format( s, w);
     * ...</PRE> liefert das Ergebnis
     * <CODE>sret = "Otto ist ein Vorname. Otto ist ein Firmenname"</CODE>.<br><br>
     * Wenn <b>s</b> oder <b>wort</b> nicht initialisiert sind wird null
     * zurueckgegeben. Falls keine Veraenderung noetig ist, wird <b>s</b>
     * unveraendert zurueckgegeben.
     *
     * @return Zeichenkette in der eingestellten Schreibweise
     * @param wort Schluesselwort in Musterschreibweise
     * @param s Zeichenkette in der Gross- und Kleinschreibung angepasst werden
     * sollen
     */
    public static String format(String s, String wort) {
        if (s == null || wort == null) {
            return null;
        }

        if (wort.isEmpty()) {
            return s;
        }

        String[] parts = s.split("(?i)" + wort, -1);

        StringBuilder resultBuilder = new StringBuilder();
        for (int i = 0; i < parts.length; i++) {
            if (i != 0) {
                resultBuilder.append(wort);
            }

            resultBuilder.append(parts[i]);
        }
        
        String result = resultBuilder.toString();
        if (result.equals(s)) {
            return s;
        }

        return result;
    }

    /**
     * Ergaenzt den Anfang jeder Zeile eines Texts <b>txt</b> mit der
     * Zeichenfolge <b>com</b>. Denkbare Anwendungen waeren das auskommentieren
     * in Java mit "//" oder in SQL mit "--". Nach der Zeichenfolge, die den
     * Kommentar einleitet soll immer noch ein Leerzeichen folgen. <br>
     * <br><b>Anwendungsbeispiel:</b><br><pre>
     *   ...
     *   String sql = "CREATE TABLE Klein\n" +
     *                "  Zeichen CHAR(1),\n" +
     *                "  Nr      INTEGER\n" +
     *                ")";
     *   String neu = comment( sql, "--");
     * ...</pre> &rArr;
     * <pre>
     *   neu = "-- CREATE TABLE Klein\n" +
     *         "--   Zeichen CHAR(1),\n" +
     *         "--   Nr      INTEGER\n" +
     *         "-- )";</pre> Wenn der Text nicht initialisiert ist, dann soll "null"
     * zurueckgegeben werden. Wenn der Kommentarstring nicht initialisiert oder
     * aus nicht sichtbaren Zeichen besteht, dann soll der urspruengliche
     * Text-String zurueckgegeben werden.
     *
     * @param txt Textblock dessen Zeilen auskommentiert werden sollen
     * @param com Zeichenfolge die einen Kommentar einleitet
     * @return Textblock aus Kommentaren
     */
    public static String comment(String txt, String com) {
        if (txt == null) {
            return null;
        }
        
        if (com == null || com.isBlank()) {
            return txt;
        }
        
        StringBuilder sb = new StringBuilder();
        String[] parts = txt.split("\n", -1);
        for (int i = 0; i < parts.length; i++) {
            sb.append(com)
              .append(" ")
              .append(parts[i]);
            
            if (i == parts.length -1) {
                continue;
            }
            
            sb.append("\n");
        }
        
        return sb.toString();
    }

    /**
     * Ermittelt die laengste Zeile eines Textes.
     * <br><br>Anwendungsbeispiel:
     * <pre>Dieser Text hat drei Zeilen.\n
     * Diese zweite Zeile ist die laengste des Textes. Sie hat 67 Zeichen.\n
     * Die dritte Zeile ist kuerzer. Die Antwort ist 67.
     * </pre> Falls der Text nicht initialisiert ist, soll -1 zurückgegeben
     * werden. Zeilenendezeichen \n sollen bei der Laenge nicht beruecksichtigt
     * werden.
     *
     * @param txt Textblock, dessen Zeilenlaengen ermittelt werden sollen
     * @return die Anzahl der Zeichen der laengsten Zeile.
     */
    public static int laengsteZeile(String txt) {
        if (txt == null) {
            return -1;
        }
        
        //return txt.lines().max(Comperator.comparing(String::length)).get().length();
        
        String[] lines = txt.split("\n", -1);
        int longestLineLength = 0;
        for (String line : lines) {
            if (longestLineLength < line.length()) {
                longestLineLength = line.length();
            }
        }
        
        return longestLineLength;
    }
}
