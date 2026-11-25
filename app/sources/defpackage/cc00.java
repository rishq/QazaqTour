package defpackage;

import ch.qos.logback.classic.Level;
import java.time.ZonedDateTime;
import java.util.ArrayList;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class cc00 {
    public static final ArrayList e;
    public final vpv a;
    public final yza b;
    public final n030 c;
    public final ofy d;

    static {
        ArrayList arrayList = new ArrayList(24);
        for (int i = 0; i < 24; i++) {
            arrayList.add(Integer.valueOf(i));
        }
        e = arrayList;
    }

    public cc00(vpv vpvVar, yza yzaVar, n030 n030Var, ofy ofyVar) {
        this.a = vpvVar;
        this.b = yzaVar;
        this.c = n030Var;
        this.d = ofyVar;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    public final Object a(long j, ZonedDateTime zonedDateTime, qlo qloVar, r78 r78Var, boolean z, yk6 yk6Var) {
        ac00 ac00Var;
        Object fctVar;
        ZonedDateTime zonedDateTime2;
        Object objA;
        long j2;
        r78 r78Var2;
        qlo qloVar2 = qloVar;
        if (yk6Var instanceof ac00) {
            ac00Var = (ac00) yk6Var;
            int i = ac00Var.n;
            if ((i & Level.ALL_INT) != 0) {
                ac00Var.n = i - Level.ALL_INT;
            } else {
                ac00Var = new ac00(this, yk6Var);
            }
        } else {
            ac00Var = new ac00(this, yk6Var);
        }
        ac00 ac00Var2 = ac00Var;
        Object obj = ac00Var2.l;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = ac00Var2.n;
        ofy ofyVar = this.d;
        if (i2 == 0) {
            hzg.W(obj);
            vok vokVarK = this.c.k();
            try {
                ect ectVar = gct.c;
                nha.Companion.getClass();
                qloVar2.getClass();
                int i3 = lha.a[qloVar2.ordinal()];
                if (i3 == 1) {
                    fctVar = nha.Temperature;
                } else if (i3 == 2) {
                    fctVar = nha.SnowDepth;
                } else if (i3 == 3) {
                    fctVar = nha.Precipitation;
                } else {
                    lr6.i(qloVar2, "Unsupported overlay type: ");
                    fctVar = null;
                }
            } catch (Throwable th) {
                ect ectVar2 = gct.c;
                fctVar = new fct(th);
            }
            Throwable thB = gct.b(fctVar);
            if (thB != null) {
                tfj.k(ofyVar.a(), "TrailOverlayRepositoryImpl", "Failed to parse overlayType " + qloVar2, thB, null, null, 24);
                return new lyi(thB);
            }
            nha nhaVar = (nha) fctVar;
            zonedDateTime2 = zonedDateTime;
            aop aopVar = new aop(this, j, zonedDateTime2, nhaVar, vokVarK, r78Var, null, (byte) 3);
            lhy lhyVar = new lhy(vokVarK, nhaVar, z, (Continuation) null);
            ac00Var2.i = zonedDateTime2;
            ac00Var2.j = qloVar2;
            ac00Var2.k = r78Var;
            ac00Var2.h = j;
            ac00Var2.n = 1;
            objA = this.b.a(aopVar, lhyVar, ac00Var2);
            if (objA == vo6Var) {
                return vo6Var;
            }
            j2 = j;
            r78Var2 = r78Var;
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j2 = ac00Var2.h;
            r78Var2 = ac00Var2.k;
            qlo qloVar3 = ac00Var2.j;
            ZonedDateTime zonedDateTime3 = ac00Var2.i;
            hzg.W(obj);
            objA = ((gct) obj).b;
            qloVar2 = qloVar3;
            zonedDateTime2 = zonedDateTime3;
        }
        Throwable thB2 = gct.b(objA);
        if (thB2 == null) {
            return new oyi((sfo) objA);
        }
        tfj.k(ofyVar.a(), "TrailOverlayRepositoryImpl", "Failed to getOverlay for trailId = " + j2 + ", date = " + zonedDateTime2 + ", overlayType = " + qloVar2 + ", dataInterval = " + r78Var2, thB2, null, null, 24);
        return new lyi(thB2);
    }
}
