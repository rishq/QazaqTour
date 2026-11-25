package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class s3p implements sgu {
    public final sgu b;
    public final sgu c;
    public final sgu d;
    public final sgu e;
    public final sgu f;

    public s3p(t90 t90Var) {
        this.b = t90Var;
        t90 t90Var2 = t90.INSTANCE;
        this.c = t90Var2;
        s90 s90Var = s90.INSTANCE;
        this.d = s90Var;
        this.e = t90Var2;
        this.f = s90Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s3p)) {
            return false;
        }
        s3p s3pVar = (s3p) obj;
        return this.b.equals(s3pVar.b) && this.c.equals(s3pVar.c) && this.d.equals(s3pVar.d) && this.e.equals(s3pVar.e) && this.f.equals(s3pVar.f);
    }

    @Override // defpackage.sgu
    public final String getDescription() {
        String description = this.b.getDescription();
        String description2 = this.c.getDescription();
        String description3 = this.d.getDescription();
        String description4 = this.e.getDescription();
        String description5 = this.f.getDescription();
        StringBuilder sbW = rr4.w("ParentBased{root:", description, ",remoteParentSampled:", description2, ",remoteParentNotSampled:");
        rr4.B(sbW, description3, ",localParentSampled:", description4, ",localParentNotSampled:");
        return u.p(sbW, description5, "}");
    }

    public final int hashCode() {
        return this.f.hashCode() + ((this.e.hashCode() + ((this.d.hashCode() + ((this.c.hashCode() + (this.b.hashCode() * 31)) * 31)) * 31)) * 31);
    }

    @Override // defpackage.sgu
    public final wgu shouldSample(ri6 ri6Var, String str, String str2, tuw tuwVar, pb2 pb2Var, List list) {
        mt2 mt2VarA = vtw.m(ri6Var).a();
        if (!mt2VarA.f) {
            return this.b.shouldSample(ri6Var, str, str2, tuwVar, pb2Var, list);
        }
        boolean z = mt2VarA.e;
        fgg fggVar = mt2VarA.c;
        if (z) {
            return (fggVar.b & 1) != 0 ? this.c.shouldSample(ri6Var, str, str2, tuwVar, pb2Var, list) : this.d.shouldSample(ri6Var, str, str2, tuwVar, pb2Var, list);
        }
        return (fggVar.b & 1) != 0 ? this.e.shouldSample(ri6Var, str, str2, tuwVar, pb2Var, list) : this.f.shouldSample(ri6Var, str, str2, tuwVar, pb2Var, list);
    }

    public final String toString() {
        return getDescription();
    }
}
