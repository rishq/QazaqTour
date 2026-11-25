package defpackage;

import android.content.Context;
import ch.qos.logback.classic.Level;
import com.alltrails.alltrails.ui.navigator.a;
import com.mapbox.geojson.Point;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class sez {
    public final al5 A;
    public final al5 B;
    public final x93 C;
    public dez D;
    public bf20 E;
    public boolean F;
    public Long G;
    public n2f H;
    public long I;
    public boolean J;
    public final qez K;
    public final pcz a;
    public final r7s b;
    public final Context c;
    public final mm00 d;
    public final x93 e;
    public final qom f;
    public final q0b g;
    public final gif h;
    public final wvh i;
    public final tgs j;
    public final to6 k;
    public final io6 l;
    public final xak m;
    public final sfk n;
    public final zt9 o;
    public final b27 p;
    public final und q;
    public final ugm r;
    public final ofm s;
    public final qfm t;
    public y1x u;
    public y1x v;
    public boolean w;
    public final v2y x;
    public final v2y y;
    public final al5 z;

    public sez(pcz pczVar, r7s r7sVar, Context context, mm00 mm00Var, x93 x93Var, qom qomVar, q0b q0bVar, gif gifVar, final s0f s0fVar, wvh wvhVar, tgs tgsVar, to6 to6Var, io6 io6Var, xak xakVar, sfk sfkVar, zt9 zt9Var, b27 b27Var, und undVar, ugm ugmVar, ofm ofmVar, qfm qfmVar) {
        pczVar.getClass();
        r7sVar.getClass();
        context.getClass();
        mm00Var.getClass();
        x93Var.getClass();
        qomVar.getClass();
        wvhVar.getClass();
        to6Var.getClass();
        io6Var.getClass();
        xakVar.getClass();
        sfkVar.getClass();
        b27Var.getClass();
        undVar.getClass();
        ugmVar.getClass();
        this.a = pczVar;
        this.b = r7sVar;
        this.c = context;
        this.d = mm00Var;
        this.e = x93Var;
        this.f = qomVar;
        this.g = q0bVar;
        this.h = gifVar;
        this.i = wvhVar;
        this.j = tgsVar;
        this.k = to6Var;
        this.l = io6Var;
        this.m = xakVar;
        this.n = sfkVar;
        this.o = zt9Var;
        this.p = b27Var;
        this.q = undVar;
        this.r = ugmVar;
        this.s = ofmVar;
        this.t = qfmVar;
        final byte b = 0;
        this.x = myh.b(new Function0() { // from class: gez
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b2 = b;
                s0f s0fVar2 = s0fVar;
                switch (b2) {
                    case 0:
                        return (a) euw.m((euw) s0fVar2.c, tos.a.b(a.class));
                    default:
                        return (aum) euw.m((euw) s0fVar2.c, tos.a.b(aum.class));
                }
            }
        });
        final byte b2 = 1;
        this.y = myh.b(new Function0() { // from class: gez
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b3 = b2;
                s0f s0fVar2 = s0fVar;
                switch (b3) {
                    case 0:
                        return (a) euw.m((euw) s0fVar2.c, tos.a.b(a.class));
                    default:
                        return (aum) euw.m((euw) s0fVar2.c, tos.a.b(aum.class));
                }
            }
        });
        this.z = new al5();
        this.A = new al5();
        this.B = new al5();
        this.C = new x93();
        this.H = n2f.NO_STATUS;
        this.K = new qez(this);
    }

    public final void a() {
        y.a("TrackRecorderWatcher", "configureMapSelection");
        al5 al5Var = this.B;
        al5Var.d();
        nhn nhnVarA = this.m.a();
        qin qinVarX = nhnVarA.x(uak.class);
        gif gifVar = this.h;
        al5Var.a(ln1.D0(qinVarX.w(gifVar), "TrackRecorderWatcher", null, null, new hez(this, (byte) 0), 6));
        al5Var.a(ln1.D0(nhnVarA.x(mak.class).w(gifVar), "TrackRecorderWatcher", null, null, new hez(this, (byte) 1), 6));
        al5Var.a(ln1.D0(nhnVarA.x(sak.class).w(gifVar), "TrackRecorderWatcher", null, null, new hez(this, (byte) 2), 6));
        al5Var.a(ln1.D0(nhnVarA.x(tak.class).w(gifVar), "TrackRecorderWatcher", null, null, new hez(this, (byte) 3), 6));
        al5Var.a(ln1.D0(nhnVarA.x(vak.class).w(gifVar), "TrackRecorderWatcher", null, null, new hez(this, (byte) 4), 6));
    }

    public final Unit b(dez dezVar, b40 b40Var) {
        if (b40Var != null) {
            int i = lez.b[this.j.k.ordinal()];
            if (i == 1) {
                y.a("TrackRecorderWatcher", "setting up recording map controller");
                a();
                this.t.l(kotlin.collections.a.c(this.j), b40Var);
            } else if (i != 2) {
                y.a("TrackRecorderWatcher", "still waiting for controller to complete integration");
            } else {
                tgs tgsVar = this.j;
                tgsVar.b = b40Var;
                tgsVar.g();
            }
        } else {
            this.t.D(this.j);
        }
        if ((dezVar != null ? dezVar.getTrackRecorderStatus() : null) == eez.RECORDING) {
            this.t.l(kotlin.collections.a.c(this.d), null);
            tgs tgsVar2 = this.j;
            tgsVar2.j = true;
            tgsVar2.i();
        } else {
            eez trackRecorderStatus = dezVar != null ? dezVar.getTrackRecorderStatus() : null;
            eez eezVar = eez.PAUSED;
            tgs tgsVar3 = this.j;
            if (trackRecorderStatus == eezVar) {
                tgsVar3.j = true;
                tgsVar3.i();
                this.t.D(this.d);
            } else {
                tgsVar3.j = false;
                tgsVar3.i();
                this.t.D(this.d);
            }
        }
        return Unit.a;
    }

    public final void c(long j) {
        y.a("TrackRecorderWatcher", "DelayHideGpsStatus: " + j);
        this.u = ln1.f0(this.k, null, null, new z32(j, (Object) this, (Continuation) null, (byte) 10), 3);
    }

    public final a d() {
        return (a) this.x.getValue();
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01d5 A[Catch: Exception -> 0x003c, TryCatch #0 {Exception -> 0x003c, blocks: (B:13:0x0037, B:77:0x0165, B:79:0x0175, B:82:0x0183, B:85:0x0194, B:88:0x01a5, B:90:0x01b3, B:92:0x01bb, B:94:0x01c1, B:96:0x01c9, B:98:0x01cd, B:100:0x01d5, B:102:0x01dc, B:101:0x01da, B:103:0x01e1, B:105:0x01ef, B:107:0x01f5, B:109:0x020e, B:110:0x0211, B:113:0x0217, B:20:0x0047, B:71:0x0152, B:73:0x0156, B:23:0x0064, B:25:0x006c, B:28:0x0074, B:33:0x0087, B:35:0x008b, B:38:0x0093, B:39:0x009c, B:62:0x0125, B:64:0x0133, B:66:0x0137, B:68:0x0143, B:40:0x00a3, B:41:0x00a8, B:42:0x00a9, B:44:0x00ad, B:45:0x00bc, B:47:0x00c2, B:49:0x00c6, B:50:0x00d5, B:51:0x00e2, B:53:0x00e6, B:54:0x00f5, B:56:0x00fb, B:58:0x00ff, B:59:0x010f, B:61:0x0117), top: B:118:0x002d }] */
    /* JADX WARN: Code duplicated, block: B:101:0x01da A[Catch: Exception -> 0x003c, TryCatch #0 {Exception -> 0x003c, blocks: (B:13:0x0037, B:77:0x0165, B:79:0x0175, B:82:0x0183, B:85:0x0194, B:88:0x01a5, B:90:0x01b3, B:92:0x01bb, B:94:0x01c1, B:96:0x01c9, B:98:0x01cd, B:100:0x01d5, B:102:0x01dc, B:101:0x01da, B:103:0x01e1, B:105:0x01ef, B:107:0x01f5, B:109:0x020e, B:110:0x0211, B:113:0x0217, B:20:0x0047, B:71:0x0152, B:73:0x0156, B:23:0x0064, B:25:0x006c, B:28:0x0074, B:33:0x0087, B:35:0x008b, B:38:0x0093, B:39:0x009c, B:62:0x0125, B:64:0x0133, B:66:0x0137, B:68:0x0143, B:40:0x00a3, B:41:0x00a8, B:42:0x00a9, B:44:0x00ad, B:45:0x00bc, B:47:0x00c2, B:49:0x00c6, B:50:0x00d5, B:51:0x00e2, B:53:0x00e6, B:54:0x00f5, B:56:0x00fb, B:58:0x00ff, B:59:0x010f, B:61:0x0117), top: B:118:0x002d }] */
    /* JADX WARN: Code duplicated, block: B:105:0x01ef A[Catch: Exception -> 0x003c, TryCatch #0 {Exception -> 0x003c, blocks: (B:13:0x0037, B:77:0x0165, B:79:0x0175, B:82:0x0183, B:85:0x0194, B:88:0x01a5, B:90:0x01b3, B:92:0x01bb, B:94:0x01c1, B:96:0x01c9, B:98:0x01cd, B:100:0x01d5, B:102:0x01dc, B:101:0x01da, B:103:0x01e1, B:105:0x01ef, B:107:0x01f5, B:109:0x020e, B:110:0x0211, B:113:0x0217, B:20:0x0047, B:71:0x0152, B:73:0x0156, B:23:0x0064, B:25:0x006c, B:28:0x0074, B:33:0x0087, B:35:0x008b, B:38:0x0093, B:39:0x009c, B:62:0x0125, B:64:0x0133, B:66:0x0137, B:68:0x0143, B:40:0x00a3, B:41:0x00a8, B:42:0x00a9, B:44:0x00ad, B:45:0x00bc, B:47:0x00c2, B:49:0x00c6, B:50:0x00d5, B:51:0x00e2, B:53:0x00e6, B:54:0x00f5, B:56:0x00fb, B:58:0x00ff, B:59:0x010f, B:61:0x0117), top: B:118:0x002d }] */
    /* JADX WARN: Code duplicated, block: B:109:0x020e A[Catch: Exception -> 0x003c, TryCatch #0 {Exception -> 0x003c, blocks: (B:13:0x0037, B:77:0x0165, B:79:0x0175, B:82:0x0183, B:85:0x0194, B:88:0x01a5, B:90:0x01b3, B:92:0x01bb, B:94:0x01c1, B:96:0x01c9, B:98:0x01cd, B:100:0x01d5, B:102:0x01dc, B:101:0x01da, B:103:0x01e1, B:105:0x01ef, B:107:0x01f5, B:109:0x020e, B:110:0x0211, B:113:0x0217, B:20:0x0047, B:71:0x0152, B:73:0x0156, B:23:0x0064, B:25:0x006c, B:28:0x0074, B:33:0x0087, B:35:0x008b, B:38:0x0093, B:39:0x009c, B:62:0x0125, B:64:0x0133, B:66:0x0137, B:68:0x0143, B:40:0x00a3, B:41:0x00a8, B:42:0x00a9, B:44:0x00ad, B:45:0x00bc, B:47:0x00c2, B:49:0x00c6, B:50:0x00d5, B:51:0x00e2, B:53:0x00e6, B:54:0x00f5, B:56:0x00fb, B:58:0x00ff, B:59:0x010f, B:61:0x0117), top: B:118:0x002d }] */
    /* JADX WARN: Code duplicated, block: B:112:0x0215 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:76:0x0163  */
    /* JADX WARN: Code duplicated, block: B:79:0x0175 A[Catch: Exception -> 0x003c, TryCatch #0 {Exception -> 0x003c, blocks: (B:13:0x0037, B:77:0x0165, B:79:0x0175, B:82:0x0183, B:85:0x0194, B:88:0x01a5, B:90:0x01b3, B:92:0x01bb, B:94:0x01c1, B:96:0x01c9, B:98:0x01cd, B:100:0x01d5, B:102:0x01dc, B:101:0x01da, B:103:0x01e1, B:105:0x01ef, B:107:0x01f5, B:109:0x020e, B:110:0x0211, B:113:0x0217, B:20:0x0047, B:71:0x0152, B:73:0x0156, B:23:0x0064, B:25:0x006c, B:28:0x0074, B:33:0x0087, B:35:0x008b, B:38:0x0093, B:39:0x009c, B:62:0x0125, B:64:0x0133, B:66:0x0137, B:68:0x0143, B:40:0x00a3, B:41:0x00a8, B:42:0x00a9, B:44:0x00ad, B:45:0x00bc, B:47:0x00c2, B:49:0x00c6, B:50:0x00d5, B:51:0x00e2, B:53:0x00e6, B:54:0x00f5, B:56:0x00fb, B:58:0x00ff, B:59:0x010f, B:61:0x0117), top: B:118:0x002d }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code duplicated, block: B:80:0x0180  */
    /* JADX WARN: Code duplicated, block: B:82:0x0183 A[Catch: Exception -> 0x003c, TryCatch #0 {Exception -> 0x003c, blocks: (B:13:0x0037, B:77:0x0165, B:79:0x0175, B:82:0x0183, B:85:0x0194, B:88:0x01a5, B:90:0x01b3, B:92:0x01bb, B:94:0x01c1, B:96:0x01c9, B:98:0x01cd, B:100:0x01d5, B:102:0x01dc, B:101:0x01da, B:103:0x01e1, B:105:0x01ef, B:107:0x01f5, B:109:0x020e, B:110:0x0211, B:113:0x0217, B:20:0x0047, B:71:0x0152, B:73:0x0156, B:23:0x0064, B:25:0x006c, B:28:0x0074, B:33:0x0087, B:35:0x008b, B:38:0x0093, B:39:0x009c, B:62:0x0125, B:64:0x0133, B:66:0x0137, B:68:0x0143, B:40:0x00a3, B:41:0x00a8, B:42:0x00a9, B:44:0x00ad, B:45:0x00bc, B:47:0x00c2, B:49:0x00c6, B:50:0x00d5, B:51:0x00e2, B:53:0x00e6, B:54:0x00f5, B:56:0x00fb, B:58:0x00ff, B:59:0x010f, B:61:0x0117), top: B:118:0x002d }] */
    /* JADX WARN: Code duplicated, block: B:83:0x0190  */
    /* JADX WARN: Code duplicated, block: B:85:0x0194 A[Catch: Exception -> 0x003c, TryCatch #0 {Exception -> 0x003c, blocks: (B:13:0x0037, B:77:0x0165, B:79:0x0175, B:82:0x0183, B:85:0x0194, B:88:0x01a5, B:90:0x01b3, B:92:0x01bb, B:94:0x01c1, B:96:0x01c9, B:98:0x01cd, B:100:0x01d5, B:102:0x01dc, B:101:0x01da, B:103:0x01e1, B:105:0x01ef, B:107:0x01f5, B:109:0x020e, B:110:0x0211, B:113:0x0217, B:20:0x0047, B:71:0x0152, B:73:0x0156, B:23:0x0064, B:25:0x006c, B:28:0x0074, B:33:0x0087, B:35:0x008b, B:38:0x0093, B:39:0x009c, B:62:0x0125, B:64:0x0133, B:66:0x0137, B:68:0x0143, B:40:0x00a3, B:41:0x00a8, B:42:0x00a9, B:44:0x00ad, B:45:0x00bc, B:47:0x00c2, B:49:0x00c6, B:50:0x00d5, B:51:0x00e2, B:53:0x00e6, B:54:0x00f5, B:56:0x00fb, B:58:0x00ff, B:59:0x010f, B:61:0x0117), top: B:118:0x002d }] */
    /* JADX WARN: Code duplicated, block: B:86:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:88:0x01a5 A[Catch: Exception -> 0x003c, TryCatch #0 {Exception -> 0x003c, blocks: (B:13:0x0037, B:77:0x0165, B:79:0x0175, B:82:0x0183, B:85:0x0194, B:88:0x01a5, B:90:0x01b3, B:92:0x01bb, B:94:0x01c1, B:96:0x01c9, B:98:0x01cd, B:100:0x01d5, B:102:0x01dc, B:101:0x01da, B:103:0x01e1, B:105:0x01ef, B:107:0x01f5, B:109:0x020e, B:110:0x0211, B:113:0x0217, B:20:0x0047, B:71:0x0152, B:73:0x0156, B:23:0x0064, B:25:0x006c, B:28:0x0074, B:33:0x0087, B:35:0x008b, B:38:0x0093, B:39:0x009c, B:62:0x0125, B:64:0x0133, B:66:0x0137, B:68:0x0143, B:40:0x00a3, B:41:0x00a8, B:42:0x00a9, B:44:0x00ad, B:45:0x00bc, B:47:0x00c2, B:49:0x00c6, B:50:0x00d5, B:51:0x00e2, B:53:0x00e6, B:54:0x00f5, B:56:0x00fb, B:58:0x00ff, B:59:0x010f, B:61:0x0117), top: B:118:0x002d }] */
    /* JADX WARN: Code duplicated, block: B:89:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:92:0x01bb A[Catch: Exception -> 0x003c, TryCatch #0 {Exception -> 0x003c, blocks: (B:13:0x0037, B:77:0x0165, B:79:0x0175, B:82:0x0183, B:85:0x0194, B:88:0x01a5, B:90:0x01b3, B:92:0x01bb, B:94:0x01c1, B:96:0x01c9, B:98:0x01cd, B:100:0x01d5, B:102:0x01dc, B:101:0x01da, B:103:0x01e1, B:105:0x01ef, B:107:0x01f5, B:109:0x020e, B:110:0x0211, B:113:0x0217, B:20:0x0047, B:71:0x0152, B:73:0x0156, B:23:0x0064, B:25:0x006c, B:28:0x0074, B:33:0x0087, B:35:0x008b, B:38:0x0093, B:39:0x009c, B:62:0x0125, B:64:0x0133, B:66:0x0137, B:68:0x0143, B:40:0x00a3, B:41:0x00a8, B:42:0x00a9, B:44:0x00ad, B:45:0x00bc, B:47:0x00c2, B:49:0x00c6, B:50:0x00d5, B:51:0x00e2, B:53:0x00e6, B:54:0x00f5, B:56:0x00fb, B:58:0x00ff, B:59:0x010f, B:61:0x0117), top: B:118:0x002d }] */
    public final Object e(dez dezVar, yk6 yk6Var) {
        rez rezVar;
        b40 b40Var;
        dez dezVar2;
        b40 b40Var2;
        sdz stats;
        Double d;
        Long l;
        Long l2;
        o3l o3lVar;
        rj00 rj00Var;
        udz location;
        vie last;
        mm00 mm00Var;
        rj00 rj00Var2;
        long jC;
        dez dezVar3 = dezVar;
        if (yk6Var instanceof rez) {
            rezVar = (rez) yk6Var;
            int i = rezVar.l;
            if ((i & Level.ALL_INT) != 0) {
                rezVar.l = i - Level.ALL_INT;
            } else {
                rezVar = new rez(this, yk6Var);
            }
        } else {
            rezVar = new rez(this, yk6Var);
        }
        Object objE0 = rezVar.j;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = rezVar.l;
        pcz pczVar = this.a;
        wu9 wu9Var = null;
        try {
            if (i2 != 0) {
                if (i2 == 1) {
                    dezVar3 = rezVar.h;
                    hzg.W(objE0);
                } else {
                    if (i2 != 2) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    b40Var2 = rezVar.i;
                    dezVar2 = rezVar.h;
                    hzg.W(objE0);
                }
                stats = dezVar2.getStats();
                a aVarD = d();
                a0a elapsedTimeInfo = dezVar2.getElapsedTimeInfo();
                if (stats != null) {
                    d = new Double(stats.getDistanceTotal());
                } else {
                    d = null;
                }
                if (stats != null) {
                    l = new Long((long) stats.getElevationGain());
                } else {
                    l = null;
                }
                if (stats != null) {
                    l2 = new Long((long) stats.getElevationLoss());
                } else {
                    l2 = null;
                }
                if (stats != null) {
                    o3lVar = new o3l(stats.getSpeedAverage());
                } else {
                    o3lVar = null;
                }
                String strJ = pczVar.j();
                rj00Var = pczVar.p0;
                if (rj00Var != null && !rj00Var.q() && c8j.A(pczVar.O) && (rj00Var2 = pczVar.p0) != null) {
                    jC = rj00Var2.c();
                    if (jC < 0) {
                        jC = wu9.s(jC);
                    } else {
                        vu9 vu9Var = wu9.c;
                    }
                    wu9Var = new wu9(jC);
                }
                aVarD.B6(new a0m(elapsedTimeInfo, d, l, l2, o3lVar, strJ, wu9Var));
                location = dezVar2.getLocation();
                if (location != null && (last = location.getLast()) != null) {
                    mm00Var = this.d;
                    mm00Var.getClass();
                    mm00Var.e = Point.fromLngLat(last.c, last.b);
                    if (mm00Var.h.isAtLeast(k7i.RESUMED)) {
                        mm00Var.d();
                    }
                }
                if (this.E == null && b40Var2 != null) {
                    aum aumVar = (aum) this.y.getValue();
                    aumVar.getClass();
                    aumVar.L.a(b40Var2);
                }
                return Unit.a;
            }
            hzg.W(objE0);
            y.a("TrackRecorderWatcher", "trackRecorderStatus: " + dezVar3.getTrackRecorderStatus());
            eez trackRecorderStatus = dezVar3.getTrackRecorderStatus();
            dez dezVar4 = this.D;
            if (trackRecorderStatus != (dezVar4 != null ? dezVar4.getTrackRecorderStatus() : null)) {
                int i3 = lez.a[dezVar3.getTrackRecorderStatus().ordinal()];
                if (i3 == 1) {
                    dez dezVar5 = this.D;
                    if (dezVar5 == null) {
                        d().B6(new kyl(this.J, true));
                    } else {
                        eez trackRecorderStatus2 = dezVar5.getTrackRecorderStatus();
                        if (trackRecorderStatus2 != null && trackRecorderStatus2 != eez.OFF) {
                            d().B6(new kyl(this.J, false));
                        }
                    }
                } else if (i3 == 2) {
                    dez dezVar6 = this.D;
                    if (dezVar6 == null) {
                        d().B6(new qyl(this.J));
                    } else {
                        eez trackRecorderStatus3 = dezVar6.getTrackRecorderStatus();
                        if (trackRecorderStatus3 != null) {
                            if (trackRecorderStatus3 != eez.OFF) {
                                d().B6(new qyl(this.J));
                            } else {
                                d().B6(new lyl());
                            }
                        }
                    }
                } else {
                    if (i3 != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                    dez dezVar7 = this.D;
                    if ((dezVar7 != null ? dezVar7.getTrackRecorderStatus() : null) != null) {
                        d().B6(e0m.b);
                    }
                    pczVar.q.a();
                }
            } else if (dezVar3.getTrackRecorderStatus() == eez.PAUSED) {
                d().B6(new kyl(this.J, true));
            }
            this.D = dezVar3;
            a aVarD2 = d();
            h40 h40Var = dezVar3.getB40.PRESENTATION_TYPE_MAP java.lang.String();
            aVarD2.B6(new wzl(h40Var != null ? h40Var.b : 0L));
            h40 h40Var2 = dezVar3.getB40.PRESENTATION_TYPE_MAP java.lang.String();
            if (h40Var2 != null) {
                long j = h40Var2.b;
                sfk sfkVar = this.n;
                rezVar.h = dezVar3;
                rezVar.l = 1;
                objE0 = sfkVar.e0(j, rezVar);
                if (objE0 == vo6Var) {
                }
            } else {
                b40Var = null;
                rezVar.h = dezVar3;
                rezVar.i = b40Var;
                rezVar.l = 2;
                if (b(dezVar3, b40Var) != vo6Var) {
                    dezVar2 = dezVar3;
                    b40Var2 = b40Var;
                    stats = dezVar2.getStats();
                    a aVarD3 = d();
                    a0a elapsedTimeInfo2 = dezVar2.getElapsedTimeInfo();
                    if (stats != null) {
                        d = new Double(stats.getDistanceTotal());
                    } else {
                        d = null;
                    }
                    if (stats != null) {
                        l = new Long((long) stats.getElevationGain());
                    } else {
                        l = null;
                    }
                    if (stats != null) {
                        l2 = new Long((long) stats.getElevationLoss());
                    } else {
                        l2 = null;
                    }
                    if (stats != null) {
                        o3lVar = new o3l(stats.getSpeedAverage());
                    } else {
                        o3lVar = null;
                    }
                    String strJ2 = pczVar.j();
                    rj00Var = pczVar.p0;
                    if (rj00Var != null) {
                        jC = rj00Var2.c();
                        if (jC < 0) {
                            jC = wu9.s(jC);
                        } else {
                            vu9 vu9Var2 = wu9.c;
                        }
                        wu9Var = new wu9(jC);
                    }
                    aVarD3.B6(new a0m(elapsedTimeInfo2, d, l, l2, o3lVar, strJ2, wu9Var));
                    location = dezVar2.getLocation();
                    if (location != null) {
                        mm00Var = this.d;
                        mm00Var.getClass();
                        mm00Var.e = Point.fromLngLat(last.c, last.b);
                        if (mm00Var.h.isAtLeast(k7i.RESUMED)) {
                            mm00Var.d();
                        }
                    }
                    if (this.E == null) {
                        aum aumVar2 = (aum) this.y.getValue();
                        aumVar2.getClass();
                        aumVar2.L.a(b40Var2);
                    }
                    return Unit.a;
                }
            }
            return vo6Var;
            b40Var = (b40) objE0;
            rezVar.h = dezVar3;
            rezVar.i = b40Var;
            rezVar.l = 2;
            if (b(dezVar3, b40Var) != vo6Var) {
                dezVar2 = dezVar3;
                b40Var2 = b40Var;
                stats = dezVar2.getStats();
                a aVarD4 = d();
                a0a elapsedTimeInfo3 = dezVar2.getElapsedTimeInfo();
                if (stats != null) {
                    d = new Double(stats.getDistanceTotal());
                } else {
                    d = null;
                }
                if (stats != null) {
                    l = new Long((long) stats.getElevationGain());
                } else {
                    l = null;
                }
                if (stats != null) {
                    l2 = new Long((long) stats.getElevationLoss());
                } else {
                    l2 = null;
                }
                if (stats != null) {
                    o3lVar = new o3l(stats.getSpeedAverage());
                } else {
                    o3lVar = null;
                }
                String strJ3 = pczVar.j();
                rj00Var = pczVar.p0;
                if (rj00Var != null) {
                    jC = rj00Var2.c();
                    if (jC < 0) {
                        jC = wu9.s(jC);
                    } else {
                        vu9 vu9Var3 = wu9.c;
                    }
                    wu9Var = new wu9(jC);
                }
                aVarD4.B6(new a0m(elapsedTimeInfo3, d, l, l2, o3lVar, strJ3, wu9Var));
                location = dezVar2.getLocation();
                if (location != null) {
                    mm00Var = this.d;
                    mm00Var.getClass();
                    mm00Var.e = Point.fromLngLat(last.c, last.b);
                    if (mm00Var.h.isAtLeast(k7i.RESUMED)) {
                        mm00Var.d();
                    }
                }
                if (this.E == null) {
                    aum aumVar3 = (aum) this.y.getValue();
                    aumVar3.getClass();
                    aumVar3.L.a(b40Var2);
                }
                return Unit.a;
            }
            return vo6Var;
        } catch (Exception e) {
            y.b("TrackRecorderWatcher", "Error handling track recording state changed", e);
        }
    }
}
