package defpackage;

import ch.qos.logback.classic.Level;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class cap {
    public final php a;
    public final ofy b;
    public final sxn c;
    public final oil d;
    public boolean e;
    public int f;
    public Integer g;
    public int h;

    public cap(php phpVar, ofy ofyVar, sxn sxnVar) {
        ofyVar.getClass();
        this.a = phpVar;
        this.b = ofyVar;
        this.c = sxnVar;
        this.d = uq50.f();
    }

    public final void a() {
        float f = 0.0f;
        float f2 = (this.e ? 100.0f : 0.0f) * 0.05f;
        Integer num = this.g;
        if (num != null) {
            int iIntValue = num.intValue();
            int i = this.f;
            if (i < 1) {
                i = 1;
            }
            float f3 = i;
            if (iIntValue < 1) {
                iIntValue = 1;
            }
            f = (f3 / iIntValue) * 100.0f;
        }
        int i2 = (int) (f2 + (f * 0.45f) + (this.h * 0.5f));
        tfj.b(this.b.a(), "ParkDownloadContentWorkerProgressTracker", d6e.h(i2, "Total Download Progress (INT): ", "%"), null, 12);
        php phpVar = this.a;
        this.c.invoke(i2 >= 100 ? new fbp(phpVar) : new hbp(phpVar, i2));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(yk6 yk6Var) {
        y9p y9pVar;
        oil oilVar;
        if (yk6Var instanceof y9p) {
            y9pVar = (y9p) yk6Var;
            int i = y9pVar.k;
            if ((i & Level.ALL_INT) != 0) {
                y9pVar.k = i - Level.ALL_INT;
            } else {
                y9pVar = new y9p(this, yk6Var);
            }
        } else {
            y9pVar = new y9p(this, yk6Var);
        }
        Object obj = y9pVar.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = y9pVar.k;
        if (i2 == 0) {
            hzg.W(obj);
            oil oilVar2 = this.d;
            y9pVar.h = oilVar2;
            y9pVar.k = 1;
            if (oilVar2.a(y9pVar) == vo6Var) {
                return vo6Var;
            }
            oilVar = oilVar2;
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            oilVar = y9pVar.h;
            hzg.W(obj);
        }
        try {
            this.e = true;
            a();
            return Unit.a;
        } finally {
            oilVar.c(null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(yk6 yk6Var) {
        z9p z9pVar;
        oil oilVar;
        if (yk6Var instanceof z9p) {
            z9pVar = (z9p) yk6Var;
            int i = z9pVar.k;
            if ((i & Level.ALL_INT) != 0) {
                z9pVar.k = i - Level.ALL_INT;
            } else {
                z9pVar = new z9p(this, yk6Var);
            }
        } else {
            z9pVar = new z9p(this, yk6Var);
        }
        Object obj = z9pVar.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = z9pVar.k;
        if (i2 == 0) {
            hzg.W(obj);
            oil oilVar2 = this.d;
            z9pVar.h = oilVar2;
            z9pVar.k = 1;
            if (oilVar2.a(z9pVar) == vo6Var) {
                return vo6Var;
            }
            oilVar = oilVar2;
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            oilVar = z9pVar.h;
            hzg.W(obj);
        }
        try {
            this.h = 100;
            a();
            return Unit.a;
        } finally {
            oilVar.c(null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object d(int i, yk6 yk6Var) {
        aap aapVar;
        oil oilVar;
        if (yk6Var instanceof aap) {
            aapVar = (aap) yk6Var;
            int i2 = aapVar.l;
            if ((i2 & Level.ALL_INT) != 0) {
                aapVar.l = i2 - Level.ALL_INT;
            } else {
                aapVar = new aap(this, yk6Var);
            }
        } else {
            aapVar = new aap(this, yk6Var);
        }
        Object obj = aapVar.j;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i3 = aapVar.l;
        if (i3 == 0) {
            hzg.W(obj);
            oil oilVar2 = this.d;
            aapVar.i = oilVar2;
            aapVar.h = i;
            aapVar.l = 1;
            if (oilVar2.a(aapVar) == vo6Var) {
                return vo6Var;
            }
            oilVar = oilVar2;
        } else {
            if (i3 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i = aapVar.h;
            oilVar = aapVar.i;
            hzg.W(obj);
        }
        try {
            this.h = i;
            a();
            return Unit.a;
        } finally {
            oilVar.c(null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object e(int i, Integer num, yk6 yk6Var) {
        bap bapVar;
        oil oilVar;
        if (yk6Var instanceof bap) {
            bapVar = (bap) yk6Var;
            int i2 = bapVar.m;
            if ((i2 & Level.ALL_INT) != 0) {
                bapVar.m = i2 - Level.ALL_INT;
            } else {
                bapVar = new bap(this, yk6Var);
            }
        } else {
            bapVar = new bap(this, yk6Var);
        }
        Object obj = bapVar.k;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i3 = bapVar.m;
        if (i3 == 0) {
            hzg.W(obj);
            bapVar.i = num;
            oilVar = this.d;
            bapVar.j = oilVar;
            bapVar.h = i;
            bapVar.m = 1;
            if (oilVar.a(bapVar) == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i3 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i = bapVar.h;
            oil oilVar2 = bapVar.j;
            Integer num2 = bapVar.i;
            hzg.W(obj);
            oilVar = oilVar2;
            num = num2;
        }
        try {
            this.f += i;
            Integer num3 = this.g;
            if (num3 != null) {
                num = num3;
            }
            this.g = num;
            a();
            return Unit.a;
        } finally {
            oilVar.c(null);
        }
    }
}
