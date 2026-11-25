package defpackage;

import android.database.Cursor;
import ch.qos.logback.classic.Level;
import com.mapbox.common.MapboxServices;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class cl00 {
    public final ti00 a;
    public final kzz b;
    public final s9 c;
    public final z340 d;
    public final io6 e;
    public final e6x f;
    public final g1s g;
    public final e6x h;
    public final g1s i;
    public final e6x j;
    public y1x k;
    public y1x l;

    public cl00(ti00 ti00Var, kzz kzzVar, s9 s9Var, z340 z340Var, io6 io6Var) {
        ti00Var.getClass();
        kzzVar.getClass();
        s9Var.getClass();
        io6Var.getClass();
        this.a = ti00Var;
        this.b = kzzVar;
        this.c = s9Var;
        this.d = z340Var;
        this.e = io6Var;
        e6x e6xVarO = al6.O(db00.a);
        this.f = e6xVarO;
        this.g = oo3.s(e6xVarO);
        e6x e6xVarO2 = al6.O(Boolean.FALSE);
        this.h = e6xVarO2;
        this.i = oo3.s(e6xVarO2);
        this.j = al6.O(oo9.i);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(b40 b40Var, yk6 yk6Var) {
        al00 al00Var;
        if (yk6Var instanceof al00) {
            al00Var = (al00) yk6Var;
            int i = al00Var.k;
            if ((i & Level.ALL_INT) != 0) {
                al00Var.k = i - Level.ALL_INT;
            } else {
                al00Var = new al00(this, yk6Var);
            }
        } else {
            al00Var = new al00(this, yk6Var);
        }
        Object objN = al00Var.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = al00Var.k;
        Object obj = null;
        byte b = 1;
        if (i2 == 0) {
            hzg.W(objN);
            byte b2 = 4;
            bfw bfwVar = new bfw(new rew(new ve(this.d, b2), b), new mqe(new jc8(b40Var.getLocalId(), (byte) 15), b2), (byte) 0);
            al00Var.h = b40Var;
            al00Var.k = 1;
            objN = p45.n(bfwVar, al00Var);
            if (objN == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            b40Var = al00Var.h;
            hzg.W(objN);
        }
        objN.getClass();
        for (Object obj2 : (Iterable) objN) {
            int i3 = ((s0k) obj2).d;
            if (i3 == 2 || i3 == 1) {
                obj = obj2;
                break;
            }
        }
        return ((s0k) obj) != null ? new no9(b40Var) : oo9.i;
    }

    public final b40 b(t60 t60Var) {
        sfk sfkVar = this.b.a;
        s9 s9Var = this.c;
        s9Var.getClass();
        ws10 ws10Var = s9Var.a.k;
        ws10Var.getClass();
        long jN = ws10Var.n();
        long j = t60Var.f.b;
        v78 v78Var = (v78) sfkVar.s;
        muj mujVar = v78Var.p;
        mujVar.getClass();
        String[] strArr = {b40.PRESENTATION_TYPE_MAP, Long.toString(jN), Long.toString(j)};
        osx osxVar = new osx(MapboxServices.MAPS);
        osxVar.b = muj.b;
        osxVar.c = "type=? AND user_id=? AND trail_id=? AND is_marked_for_deletion<>1";
        osxVar.d = strArr;
        osxVar.e = "created_at ASC, remote_id ASC";
        Cursor cursorO = mujVar.a.o(osxVar.a());
        try {
            return v78Var.k(cursorO.moveToNext() ? muj.b(cursorO) : null, true);
        } finally {
            cursorO.close();
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(t60 t60Var, b40 b40Var, yk6 yk6Var) {
        bl00 bl00Var;
        if (yk6Var instanceof bl00) {
            bl00Var = (bl00) yk6Var;
            int i = bl00Var.j;
            if ((i & Level.ALL_INT) != 0) {
                bl00Var.j = i - Level.ALL_INT;
            } else {
                bl00Var = new bl00(this, yk6Var);
            }
        } else {
            bl00Var = new bl00(this, yk6Var);
        }
        Object objK0 = bl00Var.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = bl00Var.j;
        if (i2 == 0) {
            hzg.W(objK0);
            if (b40Var != null && !(b40Var instanceof n5n)) {
                return b40Var;
            }
            sfk sfkVar = this.b.a;
            long j = t60Var.f.d;
            bl00Var.j = 1;
            objK0 = ln1.K0(sfkVar.D, new nfk(sfkVar, j, null, (byte) 2), bl00Var);
            if (objK0 == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(objK0);
        }
        b40 b40Var2 = (b40) objK0;
        return b40Var2 == null ? b40.NONE : b40Var2;
    }
}
