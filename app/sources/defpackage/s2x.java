package defpackage;

import java.util.ArrayList;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class s2x extends a310 {
    public final /* synthetic */ byte c;
    public final /* synthetic */ Object d;

    public /* synthetic */ s2x(Object obj, byte b) {
        this.c = b;
        this.d = obj;
    }

    @Override // defpackage.i410
    public boolean a() {
        switch (this.c) {
            case 1:
                return false;
            default:
                return super.a();
        }
    }

    @Override // defpackage.i410
    public boolean e() {
        switch (this.c) {
            case 1:
                return ((Map) this.d).isEmpty();
            default:
                return super.e();
        }
    }

    @Override // defpackage.a310
    public final c410 g(y210 y210Var) {
        byte b = this.c;
        Object obj = this.d;
        y210Var.getClass();
        switch (b) {
            case 0:
                if (!((ArrayList) obj).contains(y210Var)) {
                    return null;
                }
                do4 do4VarC = y210Var.C();
                do4VarC.getClass();
                return t410.k((t310) do4VarC);
            default:
                return (c410) ((Map) obj).get(y210Var);
        }
    }
}
