package defpackage;

import java.util.ArrayList;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class d630 implements f8i {
    public final /* synthetic */ mj6 b;
    public final /* synthetic */ yrp c;
    public final /* synthetic */ m6s d;
    public final /* synthetic */ els e;

    public d630(mj6 mj6Var, yrp yrpVar, m6s m6sVar, els elsVar) {
        this.b = mj6Var;
        this.c = yrpVar;
        this.d = m6sVar;
        this.e = elsVar;
    }

    @Override // defpackage.f8i
    public final void z4(l8i l8iVar, j7i j7iVar) {
        boolean z;
        c74 c74VarC = null;
        switch (c630.a[j7iVar.ordinal()]) {
            case 1:
                ln1.f0(this.b, null, yo6.UNDISPATCHED, new p23((Object) this.e, (Object) this.d, (Object) l8iVar, (Object) this, (Continuation) null, (byte) 7), 1);
                return;
            case 2:
                yrp yrpVar = this.c;
                if (yrpVar != null) {
                    oh9 oh9Var = yrpVar.c;
                    synchronized (oh9Var.c) {
                        try {
                            synchronized (oh9Var.c) {
                                z = oh9Var.a;
                            }
                            if (!z) {
                                ArrayList arrayList = (ArrayList) oh9Var.b;
                                oh9Var.b = (ArrayList) oh9Var.d;
                                oh9Var.d = arrayList;
                                oh9Var.a = true;
                                int size = arrayList.size();
                                for (int i = 0; i < size; i++) {
                                    Continuation continuation = (Continuation) arrayList.get(i);
                                    ect ectVar = gct.c;
                                    continuation.resumeWith(Unit.a);
                                }
                                arrayList.clear();
                                Unit unit = Unit.a;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
                m6s m6sVar = this.d;
                synchronized (m6sVar.c) {
                    if (m6sVar.t) {
                        m6sVar.t = false;
                        c74VarC = m6sVar.C();
                    }
                    break;
                }
                if (c74VarC != null) {
                    ect ectVar2 = gct.c;
                    ((d74) c74VarC).resumeWith(Unit.a);
                    return;
                }
                return;
            case 3:
                m6s m6sVar2 = this.d;
                synchronized (m6sVar2.c) {
                    m6sVar2.t = true;
                    Unit unit2 = Unit.a;
                }
                return;
            case 4:
                this.d.A();
                return;
            case 5:
            case 6:
            case 7:
                return;
            default:
                k530.a();
                return;
        }
    }
}
