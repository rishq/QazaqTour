package defpackage;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class x2p extends ut3 {
    public final /* synthetic */ byte c;
    public final String d;
    public final boolean e;

    public x2p(byte b, String str, boolean z) {
        this.c = b;
        switch (b) {
            case 1:
                Objects.requireNonNull(str, "name == null");
                this.d = str;
                this.e = z;
                break;
            default:
                Objects.requireNonNull(str, "name == null");
                this.d = str;
                this.e = z;
                break;
        }
    }

    @Override // defpackage.ut3
    public final void S(v6t v6tVar, Object obj) {
        String string;
        String string2;
        byte b = this.c;
        boolean z = this.e;
        String str = this.d;
        switch (b) {
            case 0:
                if (obj != null && (string = obj.toString()) != null) {
                    v6tVar.a(str, string, z);
                }
                break;
            default:
                if (obj != null && (string2 = obj.toString()) != null) {
                    v6tVar.b(str, string2, z);
                }
                break;
        }
    }
}
