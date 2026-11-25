package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class lt40 {
    public static final /* synthetic */ int c = 0;
    public final ky40 a;
    public final zx40 b;

    static {
        byte b = (byte) (0 | 1);
        if (ky40.zza == null) {
            k530.j("Null fileChecks");
            return;
        }
        if (zx40.zza == null) {
            k530.j("Null filePurpose");
            return;
        }
        if (b != 1) {
            StringBuilder sb = new StringBuilder();
            if ((b & 1) == 0) {
                sb.append(" hasDifferentDmaOwner");
            }
            k530.f("Missing required properties:".concat(String.valueOf(sb)));
            return;
        }
        byte b2 = (byte) (0 | 1);
        if (ky40.zzc == null) {
            k530.j("Null fileChecks");
            return;
        }
        if (b2 != 1) {
            StringBuilder sb2 = new StringBuilder();
            if ((b2 & 1) == 0) {
                sb2.append(" hasDifferentDmaOwner");
            }
            k530.f("Missing required properties:".concat(String.valueOf(sb2)));
            return;
        }
        byte b3 = (byte) (0 | 1);
        if (ky40.zzb == null) {
            k530.j("Null fileChecks");
        } else {
            if (b3 == 1) {
                return;
            }
            StringBuilder sb3 = new StringBuilder();
            if ((b3 & 1) == 0) {
                sb3.append(" hasDifferentDmaOwner");
            }
            k530.f("Missing required properties:".concat(String.valueOf(sb3)));
        }
    }

    public lt40(ky40 ky40Var, zx40 zx40Var) {
        this.a = ky40Var;
        this.b = zx40Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof lt40)) {
            return false;
        }
        lt40 lt40Var = (lt40) obj;
        return this.a.equals(lt40Var.a) && this.b.equals(lt40Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() ^ ((this.a.hashCode() ^ (-485106924)) * 583896283);
    }

    public final String toString() {
        return u.k("FileComplianceOptions{fileOwner=, hasDifferentDmaOwner=false, fileChecks=", String.valueOf(this.a), ", dataForwardingNotAllowedResolver=null, multipleProductIdGroupsResolver=null, filePurpose=", String.valueOf(this.b), "}");
    }
}
