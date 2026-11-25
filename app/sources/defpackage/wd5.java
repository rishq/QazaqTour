package defpackage;

import java.util.logging.Logger;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class wd5 implements mat {
    public final /* synthetic */ byte b;
    public final xp30 c;
    public final Object d;
    public Object e;
    public Function1 f;
    public final Object g;

    public wd5(xp30 xp30Var, byte b) {
        this.b = b;
        switch (b) {
            case 1:
                kvf kvfVar = new kvf((byte) 21);
                xp30Var.getClass();
                this.c = xp30Var;
                this.d = kvfVar;
                this.f = new fmy((byte) 14);
                this.g = new vaz(this);
                break;
            default:
                xp30Var.getClass();
                this.c = xp30Var;
                Logger logger = s1v.e;
                this.d = new t1v();
                this.e = new ud5();
                this.g = new ld5((byte) 0);
                break;
        }
    }

    @Override // defpackage.mat
    public final void f(fco fcoVar) {
        switch (this.b) {
            case 0:
                fcoVar.invoke((ld5) this.g);
                break;
            default:
                ((kvf) this.d).f(fcoVar);
                break;
        }
    }
}
