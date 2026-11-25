package co.datadome.sdk;

import java.util.Date;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public class DataDomeEvent {
    public final int a;
    public final String b;
    public final String c;
    public final long d = new Date().getTime();

    public DataDomeEvent(int i, String str, String str2) {
        this.a = i;
        this.b = str;
        this.c = str2;
    }

    public String customJsonString() {
        return String.format(Locale.getDefault(), "{\"id\":%d, \"message\":\"%s\", \"source\":\"%s\", \"date\":%d}", Integer.valueOf(this.a), this.b, this.c, Long.valueOf(this.d));
    }
}
