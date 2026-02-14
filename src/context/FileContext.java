package context;

import ast.expressions.Name;

import java.util.HashMap;
import java.util.Map;

/**
 * Helper to deal with text manipulation, such as cursor, file I/O, state
* */
public class FileContext {

    // text buffer
    private final StringBuilder text;

    // cursor index
    private int cursor;

    // variables
    private final Map<Name, Object> env;

    // empty file
    public FileContext() {
        this("");
    }

    // initial file
    public FileContext(String initialText) {
        this.text = new StringBuilder(initialText.replace("\r\n", "\n"));
        this.cursor = 0;
        this.env = new HashMap<>();

    }

    // full text
    public String getText() {
        return text.toString();
    }

    // cursor position
    public int getCursor() {
        return cursor;
    }

    // eof index
    public int getEof() {
        return text.length();
    }

    // set cursor (clamp)
    public void setCursor(int pos) {
        if (pos < 0) {
            cursor = 0;
            return;
        }

        int eof = getEof();
        if (pos > eof) {
            cursor = eof;
            return;

        }

        cursor = pos;
    }

    // insert at cursor
    public void insert(String s) {
        if (s == null) {
            s = "";
        }

        text.insert(cursor, s);
        cursor += s.length();
    }

    // replace string at (cursor, cursor + s.length] with s
    public void replace(String s) {
        if (s == null) s = "";

        text.replace(cursor, cursor + s.length(), s);
        cursor += s.length();
    }

    // delete n characters at [cursor, cursor + n]
    // n >= 0 is required before this is called.
    // cursor + n is required to be <= EOF before this is called.
    // i.e. restriction on n to be checked in Evaluator before deleting.
    public void delete(int n) {
        text.delete(cursor, cursor + n);
    }

    // match at cursor
    public boolean match(String s) {
        if (cursor + s.length() > getEof()) return false;
        String toMatch = text.substring(cursor, cursor + s.length());
        return s.equals(toMatch);
    }

    // declare name
    public void decl(Name name) {
        if (!env.containsKey(name)) {
            env.put(name, null);
        }
    }

    // assign name
    public void let(Name name, Object value) {
        env.put(name, value);
    }

    // check declared (for semantic checks in evaluator)
    public boolean isDeclared(Name name) {
        return env.containsKey(name);
    }

    // read value
    public Object get(Name name) {
        return env.get(name);
    }


}
