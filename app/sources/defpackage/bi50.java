package defpackage;

import android.text.TextUtils;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class bi50 {
    public final String a;
    public final String b;
    public int c;
    public long d;
    public final Integer e;

    public bi50(String str, String str2, int i, long j, Integer num) {
        this.a = str;
        this.b = str2;
        this.c = i;
        this.d = j;
        this.e = num;
    }

    public final String toString() {
        Integer num;
        int i = this.c;
        long j = this.d;
        StringBuilder sb = new StringBuilder();
        fbu.s(i, this.a, ".", ".", sb);
        sb.append(j);
        String string = sb.toString();
        String str = this.b;
        if (!TextUtils.isEmpty(str)) {
            string = d6e.B(string, ".", str);
        }
        if (!((Boolean) qb40.d.c.a(xa40.B1)).booleanValue() || (num = this.e) == null || TextUtils.isEmpty(str)) {
            return string;
        }
        return string + "." + num;
    }
}
