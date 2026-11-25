package defpackage;

import java.io.ObjectStreamException;
import java.io.Serializable;
import org.json.JSONException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ym1 implements Serializable {
    public final String b;
    public final boolean c;
    public final boolean d;
    public final String e;

    public ym1(String str, String str2, boolean z, boolean z2) {
        str.getClass();
        this.b = str;
        this.c = z;
        this.d = z2;
        this.e = str2;
    }

    private final Object readResolve() throws ObjectStreamException, JSONException {
        boolean z = this.d;
        return new zm1(this.b, this.e, this.c, z);
    }
}
