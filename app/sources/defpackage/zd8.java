package defpackage;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class zd8 {
    public static String a(Date date, oud oudVar) {
        oudVar.getClass();
        String str = new SimpleDateFormat(oudVar.getText(), Locale.getDefault()).format(date);
        str.getClass();
        return str;
    }

    public static Date b(String str, nop nopVar) throws ParseException {
        str.getClass();
        nopVar.getClass();
        Date date = new SimpleDateFormat(nopVar.getText(), Locale.getDefault()).parse(str);
        if (date != null) {
            return date;
        }
        lr6.h("Failed to parse date ".concat(str));
        return null;
    }
}
