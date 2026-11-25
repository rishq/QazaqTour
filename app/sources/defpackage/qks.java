package defpackage;

import android.content.Context;
import android.net.Uri;
import ch.qos.logback.classic.net.SyslogAppender;
import java.io.IOException;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class qks implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ qks(Object obj, Object obj2, Object obj3, byte b) {
        this.b = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
    }

    private final Object a(Object obj) {
        uhl uhlVar = (uhl) this.c;
        vf1 vf1Var = (vf1) this.d;
        Function2 function2 = (Function2) this.e;
        z1o z1oVar = (z1o) obj;
        eny enyVar = (eny) uhlVar.getValue();
        if (enyVar != null) {
            int iG = enyVar.b.g(z1oVar.a);
            uf1 uf1Var = (uf1) CollectionsKt.firstOrNull(vf1Var.b(iG, iG));
            if (uf1Var != null) {
                Uri uri = Uri.parse(((aq10) uf1Var.a).a);
                uri.getClass();
                function2.invoke(uri, vf1Var.subSequence(uf1Var.b, uf1Var.c).c);
            }
        }
        return Unit.a;
    }

    private final Object b(Object obj) throws IOException {
        s39 s39Var = (s39) this.c;
        Function1 function1 = (Function1) this.d;
        pmy pmyVar = (pmy) ((els) this.e).b;
        vly vlyVarW = s39Var.w((List) obj);
        if (pmyVar != null) {
            pmyVar.a(null, vlyVarW);
        }
        function1.invoke(vlyVarW);
        return Unit.a;
    }

    private final Object c(Object obj) {
        k930 k930Var;
        ehh ehhVar = (ehh) this.c;
        tky tkyVar = (tky) this.d;
        zks zksVar = (zks) this.e;
        aly alyVar = (aly) obj;
        byte b = 23;
        vly vlyVar = null;
        switch (sky.a[ehhVar.ordinal()]) {
            case 1:
                tkyVar.b.a(false);
                break;
            case 2:
                tkyVar.b.o();
                break;
            case 3:
                tkyVar.b.c();
                break;
            case 4:
                alyVar.e.a = null;
                if (alyVar.g.c.length() > 0) {
                    if (!tny.c(alyVar.f)) {
                        boolean zI = alyVar.i();
                        long j = alyVar.f;
                        if (!zI) {
                            int iE = tny.e(j);
                            alyVar.D(iE, iE);
                        } else {
                            int iF = tny.f(j);
                            alyVar.D(iF, iF);
                        }
                    } else {
                        alyVar.n();
                        Unit unit = Unit.a;
                    }
                }
                break;
            case 5:
                alyVar.e.a = null;
                if (alyVar.g.c.length() > 0) {
                    if (!tny.c(alyVar.f)) {
                        boolean zI2 = alyVar.i();
                        long j2 = alyVar.f;
                        if (!zI2) {
                            int iF2 = tny.f(j2);
                            alyVar.D(iF2, iF2);
                        } else {
                            int iE2 = tny.e(j2);
                            alyVar.D(iE2, iE2);
                        }
                    } else {
                        alyVar.s();
                        Unit unit2 = Unit.a;
                    }
                }
                break;
            case 6:
                alyVar.o();
                break;
            case 7:
                alyVar.t();
                break;
            case 8:
                alyVar.r();
                break;
            case 9:
                alyVar.p();
                break;
            case 10:
                alyVar.A();
                break;
            case 11:
                alyVar.l();
                break;
            case 12:
                alyVar.B();
                break;
            case 13:
                alyVar.m();
                break;
            case 14:
                alyVar.z();
                break;
            case 15:
                alyVar.w();
                break;
            case 16:
                alyVar.x();
                break;
            case 17:
                alyVar.y();
                break;
            case 18:
                alyVar.v();
                break;
            case 19:
                alyVar.u();
                break;
            case 20:
                List listA = alyVar.a(new byx(b));
                if (listA != null) {
                    tkyVar.a(listA);
                    Unit unit3 = Unit.a;
                }
                break;
            case 21:
                List listA2 = alyVar.a(new byx((byte) 24));
                if (listA2 != null) {
                    tkyVar.a(listA2);
                    Unit unit4 = Unit.a;
                }
                break;
            case 22:
                List listA3 = alyVar.a(new byx((byte) 25));
                if (listA3 != null) {
                    tkyVar.a(listA3);
                    Unit unit5 = Unit.a;
                }
                break;
            case 23:
                List listA4 = alyVar.a(new byx((byte) 26));
                if (listA4 != null) {
                    tkyVar.a(listA4);
                    Unit unit6 = Unit.a;
                }
                break;
            case 24:
                List listA5 = alyVar.a(new byx((byte) 27));
                if (listA5 != null) {
                    tkyVar.a(listA5);
                    Unit unit7 = Unit.a;
                }
                break;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                List listA6 = alyVar.a(new byx((byte) 28));
                if (listA6 != null) {
                    tkyVar.a(listA6);
                    Unit unit8 = Unit.a;
                }
                break;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                if (tkyVar.e) {
                    zksVar.b = tkyVar.a.x.c.r.b(tkyVar.k);
                } else {
                    tkyVar.a(a.c(new g45("\n", 1)));
                }
                Unit unit9 = Unit.a;
                break;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                if (tkyVar.e) {
                    zksVar.b = false;
                } else {
                    tkyVar.a(a.c(new g45(SyslogAppender.DEFAULT_STACKTRACE_PATTERN, 1)));
                }
                Unit unit10 = Unit.a;
                break;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                alyVar.e.a = null;
                vf1 vf1Var = alyVar.g;
                if (vf1Var.c.length() > 0) {
                    alyVar.D(0, vf1Var.c.length());
                }
                break;
            case ct10.FEATUREAUDIENCES_FIELD_NUMBER /* 29 */:
                alyVar.n();
                alyVar.C();
                break;
            case 30:
                alyVar.s();
                alyVar.C();
                break;
            case ct10.CREATEDDATE_FIELD_NUMBER /* 31 */:
                alyVar.o();
                alyVar.C();
                break;
            case 32:
                alyVar.t();
                alyVar.C();
                break;
            case ct10.IDENTITYSERVICEREFRESHTOKEN_FIELD_NUMBER /* 33 */:
                alyVar.r();
                alyVar.C();
                break;
            case ct10.IDENTITYSERVICEAUTHTOKENEXPIRY_FIELD_NUMBER /* 34 */:
                alyVar.p();
                alyVar.C();
                break;
            case ct10.FEATUREENTITLEMENTS_FIELD_NUMBER /* 35 */:
                alyVar.z();
                alyVar.C();
                break;
            case ct10.SERVERPREVIEWABLEFEATURES_FIELD_NUMBER /* 36 */:
                alyVar.w();
                alyVar.C();
                break;
            case ct10.SUBSCRIPTIONTIER_FIELD_NUMBER /* 37 */:
                alyVar.x();
                alyVar.C();
                break;
            case ct10.ISPLUSTOPEAKDISCOUNTELIGIBLE_FIELD_NUMBER /* 38 */:
                alyVar.y();
                alyVar.C();
                break;
            case ct10.CANPURCHASENEWSUBSCRIPTION_FIELD_NUMBER /* 39 */:
                alyVar.A();
                alyVar.C();
                break;
            case 40:
                alyVar.l();
                alyVar.C();
                break;
            case 41:
                alyVar.B();
                alyVar.C();
                break;
            case ct10.PHONENUMBER_FIELD_NUMBER /* 42 */:
                alyVar.m();
                alyVar.C();
                break;
            case ct10.UUID_FIELD_NUMBER /* 43 */:
                alyVar.v();
                alyVar.C();
                break;
            case 44:
                alyVar.u();
                alyVar.C();
                break;
            case 45:
                alyVar.e.a = null;
                if (alyVar.g.c.length() > 0) {
                    long j3 = alyVar.f;
                    int i = tny.c;
                    int i2 = (int) (j3 & 4294967295L);
                    alyVar.D(i2, i2);
                }
                break;
            case 46:
                tkyVar.h.a(alyVar.h());
                qa10 qa10Var = tkyVar.h;
                k930 k930Var2 = qa10Var.a;
                if (k930Var2 != null && (k930Var = (k930) k930Var2.c) != null) {
                    qa10Var.a = k930Var;
                    qa10Var.c -= ((vly) k930Var2.d).a.c.length();
                    qa10Var.b = new k930(qa10Var.b, (vly) k930Var2.d, b);
                    vlyVar = (vly) k930Var.d;
                }
                if (vlyVar != null) {
                    tkyVar.j.invoke(vlyVar);
                    Unit unit11 = Unit.a;
                }
                break;
            case 47:
                qa10 qa10Var2 = tkyVar.h;
                k930 k930Var3 = qa10Var2.b;
                if (k930Var3 != null) {
                    qa10Var2.b = (k930) k930Var3.c;
                    vly vlyVar2 = (vly) k930Var3.d;
                    qa10Var2.a = new k930(qa10Var2.a, vlyVar2, b);
                    qa10Var2.c = vlyVar2.a.c.length() + qa10Var2.c;
                    vlyVar = (vly) k930Var3.d;
                }
                if (vlyVar != null) {
                    tkyVar.j.invoke(vlyVar);
                    Unit unit12 = Unit.a;
                }
                break;
            case 48:
            case 49:
                Unit unit13 = Unit.a;
                break;
            default:
                k530.a();
                return null;
        }
        return Unit.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final Object e(Object obj) {
        final lly llyVar = (lly) this.c;
        to6 to6Var = (to6) this.d;
        Context context = (Context) this.e;
        bjy bjyVar = (bjy) obj;
        bjyVar.a();
        boolean z = false;
        z = false;
        final byte b = 1;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        Object[] objArr4 = 0;
        Object[] objArr5 = 0;
        byte b2 = 28;
        byte b3 = 4;
        eg4.T(bjyVar, context.getResources(), mjy.Cut, (tny.c(llyVar.l().b) || !llyVar.h() || (llyVar.f instanceof lqp) || llyVar.h == null) ? false : true, new j6f(new ycv(b2, to6Var, new hly(llyVar, null, b)), 0 == true ? 1 : 0, b3));
        final byte b4 = 2;
        eg4.T(bjyVar, context.getResources(), mjy.Copy, (tny.c(llyVar.l().b) || (llyVar.f instanceof lqp) || llyVar.h == null) ? false : true, new j6f(new ycv(b2, to6Var, new hly(llyVar, objArr5 == true ? 1 : 0, b4)), objArr4 == true ? 1 : 0, b3));
        eg4.T(bjyVar, context.getResources(), mjy.Paste, llyVar.h() && ((Boolean) ((nqw) llyVar.x).getValue()).booleanValue() && llyVar.h != null, new j6f(new ycv(b2, to6Var, new hly(llyVar, objArr3 == true ? 1 : 0, (byte) 3)), objArr2 == true ? 1 : 0, b3));
        mjy mjyVar = mjy.SelectAll;
        boolean z2 = tny.d(llyVar.l().b) != llyVar.l().a.c.length();
        final byte b5 = z ? (byte) 1 : (byte) 0;
        eg4.T(bjyVar, context.getResources(), mjyVar, z2, new j6f(new Function0() { // from class: oly
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b6 = b;
                lly llyVar2 = llyVar;
                switch (b6) {
                    case 0:
                        return Boolean.valueOf(!llyVar2.B);
                    case 1:
                        vly vlyVarB = lly.b(llyVar2.l().a, uny.a(0, llyVar2.l().a.c.length()));
                        llyVar2.c.invoke(vlyVarB);
                        long j = vlyVarB.b;
                        llyVar2.w = new tny(j);
                        llyVar2.u = vly.a(llyVar2.u, null, j, 5);
                        llyVar2.e(true);
                        return Unit.a;
                    default:
                        Function0 function0 = llyVar2.g;
                        if (function0 != null) {
                            function0.invoke();
                        }
                        return Unit.a;
                }
            }
        }, new Function0() { // from class: oly
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b6 = b5;
                lly llyVar2 = llyVar;
                switch (b6) {
                    case 0:
                        return Boolean.valueOf(!llyVar2.B);
                    case 1:
                        vly vlyVarB = lly.b(llyVar2.l().a, uny.a(0, llyVar2.l().a.c.length()));
                        llyVar2.c.invoke(vlyVarB);
                        long j = vlyVarB.b;
                        llyVar2.w = new tny(j);
                        llyVar2.u = vly.a(llyVar2.u, null, j, 5);
                        llyVar2.e(true);
                        return Unit.a;
                    default:
                        Function0 function0 = llyVar2.g;
                        if (function0 != null) {
                            function0.invoke();
                        }
                        return Unit.a;
                }
            }
        }, b3));
        mjy mjyVar2 = mjy.Autofill;
        if (llyVar.h() && tny.c(llyVar.l().b)) {
            z = true;
        }
        eg4.T(bjyVar, context.getResources(), mjyVar2, z, new j6f(new Function0() { // from class: oly
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b6 = b4;
                lly llyVar2 = llyVar;
                switch (b6) {
                    case 0:
                        return Boolean.valueOf(!llyVar2.B);
                    case 1:
                        vly vlyVarB = lly.b(llyVar2.l().a, uny.a(0, llyVar2.l().a.c.length()));
                        llyVar2.c.invoke(vlyVarB);
                        long j = vlyVarB.b;
                        llyVar2.w = new tny(j);
                        llyVar2.u = vly.a(llyVar2.u, null, j, 5);
                        llyVar2.e(true);
                        return Unit.a;
                    default:
                        Function0 function0 = llyVar2.g;
                        if (function0 != null) {
                            function0.invoke();
                        }
                        return Unit.a;
                }
            }
        }, objArr == true ? 1 : 0, b3));
        bjyVar.a();
        return Unit.a;
    }

    private final Object f(Object obj) {
        cot cotVar = (cot) this.c;
        skt sktVar = (skt) this.d;
        cr0 cr0Var = (cr0) this.e;
        pnt pntVar = (pnt) obj;
        pntVar.getClass();
        if (pntVar instanceof ont) {
            sktVar.g3(cotVar.a, cotVar.c, cr0Var);
            return Unit.a;
        }
        if ((pntVar instanceof mnt) || (pntVar instanceof nnt)) {
            vgk.m(pntVar, " should not appear in third party review dropdown");
            return null;
        }
        k530.a();
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:180:0x0561  */
    /* JADX WARN: Code duplicated, block: B:270:0x082c A[Catch: all -> 0x059f, TryCatch #1 {all -> 0x059f, blocks: (B:184:0x0584, B:185:0x0589, B:187:0x058f, B:190:0x05a2, B:191:0x0665, B:193:0x066b, B:195:0x0677, B:197:0x0684, B:199:0x068e, B:200:0x0696, B:202:0x06a0, B:203:0x06a8, B:205:0x06b2, B:206:0x06ba, B:208:0x06cc, B:210:0x06d9, B:211:0x06f7, B:213:0x06fd, B:217:0x0714, B:222:0x0730, B:227:0x0746, B:232:0x0758, B:236:0x0773, B:240:0x078e, B:245:0x07c2, B:250:0x07d1, B:252:0x07dd, B:258:0x07f7, B:262:0x0809, B:267:0x081e, B:268:0x0826, B:270:0x082c, B:272:0x0834, B:274:0x083c, B:284:0x0866, B:288:0x087c, B:292:0x088e, B:296:0x08a0, B:301:0x08b5, B:302:0x08bd, B:304:0x08c3, B:309:0x08d1, B:313:0x08e2, B:317:0x08ee, B:318:0x08f5, B:321:0x0906, B:323:0x0918, B:325:0x0926, B:327:0x0934, B:329:0x094e, B:330:0x097e, B:331:0x0983, B:332:0x0984, B:333:0x0989, B:334:0x098a, B:335:0x098f, B:336:0x0990, B:337:0x0995, B:338:0x0996, B:339:0x099b, B:316:0x08ea, B:312:0x08d9, B:300:0x08ac, B:295:0x0898, B:291:0x0886, B:287:0x0870, B:266:0x0815, B:261:0x0801, B:244:0x07b2, B:239:0x0782, B:235:0x0767, B:231:0x0751, B:226:0x073b, B:221:0x0729, B:216:0x070a), top: B:365:0x0584 }] */
    /* JADX WARN: Code duplicated, block: B:272:0x0834 A[Catch: all -> 0x059f, TryCatch #1 {all -> 0x059f, blocks: (B:184:0x0584, B:185:0x0589, B:187:0x058f, B:190:0x05a2, B:191:0x0665, B:193:0x066b, B:195:0x0677, B:197:0x0684, B:199:0x068e, B:200:0x0696, B:202:0x06a0, B:203:0x06a8, B:205:0x06b2, B:206:0x06ba, B:208:0x06cc, B:210:0x06d9, B:211:0x06f7, B:213:0x06fd, B:217:0x0714, B:222:0x0730, B:227:0x0746, B:232:0x0758, B:236:0x0773, B:240:0x078e, B:245:0x07c2, B:250:0x07d1, B:252:0x07dd, B:258:0x07f7, B:262:0x0809, B:267:0x081e, B:268:0x0826, B:270:0x082c, B:272:0x0834, B:274:0x083c, B:284:0x0866, B:288:0x087c, B:292:0x088e, B:296:0x08a0, B:301:0x08b5, B:302:0x08bd, B:304:0x08c3, B:309:0x08d1, B:313:0x08e2, B:317:0x08ee, B:318:0x08f5, B:321:0x0906, B:323:0x0918, B:325:0x0926, B:327:0x0934, B:329:0x094e, B:330:0x097e, B:331:0x0983, B:332:0x0984, B:333:0x0989, B:334:0x098a, B:335:0x098f, B:336:0x0990, B:337:0x0995, B:338:0x0996, B:339:0x099b, B:316:0x08ea, B:312:0x08d9, B:300:0x08ac, B:295:0x0898, B:291:0x0886, B:287:0x0870, B:266:0x0815, B:261:0x0801, B:244:0x07b2, B:239:0x0782, B:235:0x0767, B:231:0x0751, B:226:0x073b, B:221:0x0729, B:216:0x070a), top: B:365:0x0584 }] */
    /* JADX WARN: Code duplicated, block: B:274:0x083c A[Catch: all -> 0x059f, TryCatch #1 {all -> 0x059f, blocks: (B:184:0x0584, B:185:0x0589, B:187:0x058f, B:190:0x05a2, B:191:0x0665, B:193:0x066b, B:195:0x0677, B:197:0x0684, B:199:0x068e, B:200:0x0696, B:202:0x06a0, B:203:0x06a8, B:205:0x06b2, B:206:0x06ba, B:208:0x06cc, B:210:0x06d9, B:211:0x06f7, B:213:0x06fd, B:217:0x0714, B:222:0x0730, B:227:0x0746, B:232:0x0758, B:236:0x0773, B:240:0x078e, B:245:0x07c2, B:250:0x07d1, B:252:0x07dd, B:258:0x07f7, B:262:0x0809, B:267:0x081e, B:268:0x0826, B:270:0x082c, B:272:0x0834, B:274:0x083c, B:284:0x0866, B:288:0x087c, B:292:0x088e, B:296:0x08a0, B:301:0x08b5, B:302:0x08bd, B:304:0x08c3, B:309:0x08d1, B:313:0x08e2, B:317:0x08ee, B:318:0x08f5, B:321:0x0906, B:323:0x0918, B:325:0x0926, B:327:0x0934, B:329:0x094e, B:330:0x097e, B:331:0x0983, B:332:0x0984, B:333:0x0989, B:334:0x098a, B:335:0x098f, B:336:0x0990, B:337:0x0995, B:338:0x0996, B:339:0x099b, B:316:0x08ea, B:312:0x08d9, B:300:0x08ac, B:295:0x0898, B:291:0x0886, B:287:0x0870, B:266:0x0815, B:261:0x0801, B:244:0x07b2, B:239:0x0782, B:235:0x0767, B:231:0x0751, B:226:0x073b, B:221:0x0729, B:216:0x070a), top: B:365:0x0584 }] */
    /* JADX WARN: Code duplicated, block: B:276:0x0846  */
    /* JADX WARN: Code duplicated, block: B:277:0x0847  */
    /* JADX WARN: Code duplicated, block: B:279:0x0857  */
    /* JADX WARN: Code duplicated, block: B:281:0x085c  */
    /* JADX WARN: Code duplicated, block: B:283:0x0861  */
    /* JADX WARN: Code duplicated, block: B:286:0x086c  */
    /* JADX WARN: Code duplicated, block: B:287:0x0870 A[Catch: all -> 0x059f, TryCatch #1 {all -> 0x059f, blocks: (B:184:0x0584, B:185:0x0589, B:187:0x058f, B:190:0x05a2, B:191:0x0665, B:193:0x066b, B:195:0x0677, B:197:0x0684, B:199:0x068e, B:200:0x0696, B:202:0x06a0, B:203:0x06a8, B:205:0x06b2, B:206:0x06ba, B:208:0x06cc, B:210:0x06d9, B:211:0x06f7, B:213:0x06fd, B:217:0x0714, B:222:0x0730, B:227:0x0746, B:232:0x0758, B:236:0x0773, B:240:0x078e, B:245:0x07c2, B:250:0x07d1, B:252:0x07dd, B:258:0x07f7, B:262:0x0809, B:267:0x081e, B:268:0x0826, B:270:0x082c, B:272:0x0834, B:274:0x083c, B:284:0x0866, B:288:0x087c, B:292:0x088e, B:296:0x08a0, B:301:0x08b5, B:302:0x08bd, B:304:0x08c3, B:309:0x08d1, B:313:0x08e2, B:317:0x08ee, B:318:0x08f5, B:321:0x0906, B:323:0x0918, B:325:0x0926, B:327:0x0934, B:329:0x094e, B:330:0x097e, B:331:0x0983, B:332:0x0984, B:333:0x0989, B:334:0x098a, B:335:0x098f, B:336:0x0990, B:337:0x0995, B:338:0x0996, B:339:0x099b, B:316:0x08ea, B:312:0x08d9, B:300:0x08ac, B:295:0x0898, B:291:0x0886, B:287:0x0870, B:266:0x0815, B:261:0x0801, B:244:0x07b2, B:239:0x0782, B:235:0x0767, B:231:0x0751, B:226:0x073b, B:221:0x0729, B:216:0x070a), top: B:365:0x0584 }] */
    /* JADX WARN: Code duplicated, block: B:28:0x0093  */
    /* JADX WARN: Code duplicated, block: B:290:0x0882  */
    /* JADX WARN: Code duplicated, block: B:291:0x0886 A[Catch: all -> 0x059f, TryCatch #1 {all -> 0x059f, blocks: (B:184:0x0584, B:185:0x0589, B:187:0x058f, B:190:0x05a2, B:191:0x0665, B:193:0x066b, B:195:0x0677, B:197:0x0684, B:199:0x068e, B:200:0x0696, B:202:0x06a0, B:203:0x06a8, B:205:0x06b2, B:206:0x06ba, B:208:0x06cc, B:210:0x06d9, B:211:0x06f7, B:213:0x06fd, B:217:0x0714, B:222:0x0730, B:227:0x0746, B:232:0x0758, B:236:0x0773, B:240:0x078e, B:245:0x07c2, B:250:0x07d1, B:252:0x07dd, B:258:0x07f7, B:262:0x0809, B:267:0x081e, B:268:0x0826, B:270:0x082c, B:272:0x0834, B:274:0x083c, B:284:0x0866, B:288:0x087c, B:292:0x088e, B:296:0x08a0, B:301:0x08b5, B:302:0x08bd, B:304:0x08c3, B:309:0x08d1, B:313:0x08e2, B:317:0x08ee, B:318:0x08f5, B:321:0x0906, B:323:0x0918, B:325:0x0926, B:327:0x0934, B:329:0x094e, B:330:0x097e, B:331:0x0983, B:332:0x0984, B:333:0x0989, B:334:0x098a, B:335:0x098f, B:336:0x0990, B:337:0x0995, B:338:0x0996, B:339:0x099b, B:316:0x08ea, B:312:0x08d9, B:300:0x08ac, B:295:0x0898, B:291:0x0886, B:287:0x0870, B:266:0x0815, B:261:0x0801, B:244:0x07b2, B:239:0x0782, B:235:0x0767, B:231:0x0751, B:226:0x073b, B:221:0x0729, B:216:0x070a), top: B:365:0x0584 }] */
    /* JADX WARN: Code duplicated, block: B:294:0x0894  */
    /* JADX WARN: Code duplicated, block: B:295:0x0898 A[Catch: all -> 0x059f, TryCatch #1 {all -> 0x059f, blocks: (B:184:0x0584, B:185:0x0589, B:187:0x058f, B:190:0x05a2, B:191:0x0665, B:193:0x066b, B:195:0x0677, B:197:0x0684, B:199:0x068e, B:200:0x0696, B:202:0x06a0, B:203:0x06a8, B:205:0x06b2, B:206:0x06ba, B:208:0x06cc, B:210:0x06d9, B:211:0x06f7, B:213:0x06fd, B:217:0x0714, B:222:0x0730, B:227:0x0746, B:232:0x0758, B:236:0x0773, B:240:0x078e, B:245:0x07c2, B:250:0x07d1, B:252:0x07dd, B:258:0x07f7, B:262:0x0809, B:267:0x081e, B:268:0x0826, B:270:0x082c, B:272:0x0834, B:274:0x083c, B:284:0x0866, B:288:0x087c, B:292:0x088e, B:296:0x08a0, B:301:0x08b5, B:302:0x08bd, B:304:0x08c3, B:309:0x08d1, B:313:0x08e2, B:317:0x08ee, B:318:0x08f5, B:321:0x0906, B:323:0x0918, B:325:0x0926, B:327:0x0934, B:329:0x094e, B:330:0x097e, B:331:0x0983, B:332:0x0984, B:333:0x0989, B:334:0x098a, B:335:0x098f, B:336:0x0990, B:337:0x0995, B:338:0x0996, B:339:0x099b, B:316:0x08ea, B:312:0x08d9, B:300:0x08ac, B:295:0x0898, B:291:0x0886, B:287:0x0870, B:266:0x0815, B:261:0x0801, B:244:0x07b2, B:239:0x0782, B:235:0x0767, B:231:0x0751, B:226:0x073b, B:221:0x0729, B:216:0x070a), top: B:365:0x0584 }] */
    /* JADX WARN: Code duplicated, block: B:298:0x08a6  */
    /* JADX WARN: Code duplicated, block: B:300:0x08ac A[Catch: all -> 0x059f, TryCatch #1 {all -> 0x059f, blocks: (B:184:0x0584, B:185:0x0589, B:187:0x058f, B:190:0x05a2, B:191:0x0665, B:193:0x066b, B:195:0x0677, B:197:0x0684, B:199:0x068e, B:200:0x0696, B:202:0x06a0, B:203:0x06a8, B:205:0x06b2, B:206:0x06ba, B:208:0x06cc, B:210:0x06d9, B:211:0x06f7, B:213:0x06fd, B:217:0x0714, B:222:0x0730, B:227:0x0746, B:232:0x0758, B:236:0x0773, B:240:0x078e, B:245:0x07c2, B:250:0x07d1, B:252:0x07dd, B:258:0x07f7, B:262:0x0809, B:267:0x081e, B:268:0x0826, B:270:0x082c, B:272:0x0834, B:274:0x083c, B:284:0x0866, B:288:0x087c, B:292:0x088e, B:296:0x08a0, B:301:0x08b5, B:302:0x08bd, B:304:0x08c3, B:309:0x08d1, B:313:0x08e2, B:317:0x08ee, B:318:0x08f5, B:321:0x0906, B:323:0x0918, B:325:0x0926, B:327:0x0934, B:329:0x094e, B:330:0x097e, B:331:0x0983, B:332:0x0984, B:333:0x0989, B:334:0x098a, B:335:0x098f, B:336:0x0990, B:337:0x0995, B:338:0x0996, B:339:0x099b, B:316:0x08ea, B:312:0x08d9, B:300:0x08ac, B:295:0x0898, B:291:0x0886, B:287:0x0870, B:266:0x0815, B:261:0x0801, B:244:0x07b2, B:239:0x0782, B:235:0x0767, B:231:0x0751, B:226:0x073b, B:221:0x0729, B:216:0x070a), top: B:365:0x0584 }] */
    /* JADX WARN: Code duplicated, block: B:304:0x08c3 A[Catch: all -> 0x059f, TryCatch #1 {all -> 0x059f, blocks: (B:184:0x0584, B:185:0x0589, B:187:0x058f, B:190:0x05a2, B:191:0x0665, B:193:0x066b, B:195:0x0677, B:197:0x0684, B:199:0x068e, B:200:0x0696, B:202:0x06a0, B:203:0x06a8, B:205:0x06b2, B:206:0x06ba, B:208:0x06cc, B:210:0x06d9, B:211:0x06f7, B:213:0x06fd, B:217:0x0714, B:222:0x0730, B:227:0x0746, B:232:0x0758, B:236:0x0773, B:240:0x078e, B:245:0x07c2, B:250:0x07d1, B:252:0x07dd, B:258:0x07f7, B:262:0x0809, B:267:0x081e, B:268:0x0826, B:270:0x082c, B:272:0x0834, B:274:0x083c, B:284:0x0866, B:288:0x087c, B:292:0x088e, B:296:0x08a0, B:301:0x08b5, B:302:0x08bd, B:304:0x08c3, B:309:0x08d1, B:313:0x08e2, B:317:0x08ee, B:318:0x08f5, B:321:0x0906, B:323:0x0918, B:325:0x0926, B:327:0x0934, B:329:0x094e, B:330:0x097e, B:331:0x0983, B:332:0x0984, B:333:0x0989, B:334:0x098a, B:335:0x098f, B:336:0x0990, B:337:0x0995, B:338:0x0996, B:339:0x099b, B:316:0x08ea, B:312:0x08d9, B:300:0x08ac, B:295:0x0898, B:291:0x0886, B:287:0x0870, B:266:0x0815, B:261:0x0801, B:244:0x07b2, B:239:0x0782, B:235:0x0767, B:231:0x0751, B:226:0x073b, B:221:0x0729, B:216:0x070a), top: B:365:0x0584 }] */
    /* JADX WARN: Code duplicated, block: B:306:0x08cb  */
    /* JADX WARN: Code duplicated, block: B:307:0x08cc  */
    /* JADX WARN: Code duplicated, block: B:308:0x08cf  */
    /* JADX WARN: Code duplicated, block: B:311:0x08d7  */
    /* JADX WARN: Code duplicated, block: B:312:0x08d9 A[Catch: all -> 0x059f, TryCatch #1 {all -> 0x059f, blocks: (B:184:0x0584, B:185:0x0589, B:187:0x058f, B:190:0x05a2, B:191:0x0665, B:193:0x066b, B:195:0x0677, B:197:0x0684, B:199:0x068e, B:200:0x0696, B:202:0x06a0, B:203:0x06a8, B:205:0x06b2, B:206:0x06ba, B:208:0x06cc, B:210:0x06d9, B:211:0x06f7, B:213:0x06fd, B:217:0x0714, B:222:0x0730, B:227:0x0746, B:232:0x0758, B:236:0x0773, B:240:0x078e, B:245:0x07c2, B:250:0x07d1, B:252:0x07dd, B:258:0x07f7, B:262:0x0809, B:267:0x081e, B:268:0x0826, B:270:0x082c, B:272:0x0834, B:274:0x083c, B:284:0x0866, B:288:0x087c, B:292:0x088e, B:296:0x08a0, B:301:0x08b5, B:302:0x08bd, B:304:0x08c3, B:309:0x08d1, B:313:0x08e2, B:317:0x08ee, B:318:0x08f5, B:321:0x0906, B:323:0x0918, B:325:0x0926, B:327:0x0934, B:329:0x094e, B:330:0x097e, B:331:0x0983, B:332:0x0984, B:333:0x0989, B:334:0x098a, B:335:0x098f, B:336:0x0990, B:337:0x0995, B:338:0x0996, B:339:0x099b, B:316:0x08ea, B:312:0x08d9, B:300:0x08ac, B:295:0x0898, B:291:0x0886, B:287:0x0870, B:266:0x0815, B:261:0x0801, B:244:0x07b2, B:239:0x0782, B:235:0x0767, B:231:0x0751, B:226:0x073b, B:221:0x0729, B:216:0x070a), top: B:365:0x0584 }] */
    /* JADX WARN: Code duplicated, block: B:315:0x08e8  */
    /* JADX WARN: Code duplicated, block: B:316:0x08ea A[Catch: all -> 0x059f, TryCatch #1 {all -> 0x059f, blocks: (B:184:0x0584, B:185:0x0589, B:187:0x058f, B:190:0x05a2, B:191:0x0665, B:193:0x066b, B:195:0x0677, B:197:0x0684, B:199:0x068e, B:200:0x0696, B:202:0x06a0, B:203:0x06a8, B:205:0x06b2, B:206:0x06ba, B:208:0x06cc, B:210:0x06d9, B:211:0x06f7, B:213:0x06fd, B:217:0x0714, B:222:0x0730, B:227:0x0746, B:232:0x0758, B:236:0x0773, B:240:0x078e, B:245:0x07c2, B:250:0x07d1, B:252:0x07dd, B:258:0x07f7, B:262:0x0809, B:267:0x081e, B:268:0x0826, B:270:0x082c, B:272:0x0834, B:274:0x083c, B:284:0x0866, B:288:0x087c, B:292:0x088e, B:296:0x08a0, B:301:0x08b5, B:302:0x08bd, B:304:0x08c3, B:309:0x08d1, B:313:0x08e2, B:317:0x08ee, B:318:0x08f5, B:321:0x0906, B:323:0x0918, B:325:0x0926, B:327:0x0934, B:329:0x094e, B:330:0x097e, B:331:0x0983, B:332:0x0984, B:333:0x0989, B:334:0x098a, B:335:0x098f, B:336:0x0990, B:337:0x0995, B:338:0x0996, B:339:0x099b, B:316:0x08ea, B:312:0x08d9, B:300:0x08ac, B:295:0x0898, B:291:0x0886, B:287:0x0870, B:266:0x0815, B:261:0x0801, B:244:0x07b2, B:239:0x0782, B:235:0x0767, B:231:0x0751, B:226:0x073b, B:221:0x0729, B:216:0x070a), top: B:365:0x0584 }] */
    /* JADX WARN: Code duplicated, block: B:321:0x0906 A[Catch: all -> 0x059f, TRY_ENTER, TryCatch #1 {all -> 0x059f, blocks: (B:184:0x0584, B:185:0x0589, B:187:0x058f, B:190:0x05a2, B:191:0x0665, B:193:0x066b, B:195:0x0677, B:197:0x0684, B:199:0x068e, B:200:0x0696, B:202:0x06a0, B:203:0x06a8, B:205:0x06b2, B:206:0x06ba, B:208:0x06cc, B:210:0x06d9, B:211:0x06f7, B:213:0x06fd, B:217:0x0714, B:222:0x0730, B:227:0x0746, B:232:0x0758, B:236:0x0773, B:240:0x078e, B:245:0x07c2, B:250:0x07d1, B:252:0x07dd, B:258:0x07f7, B:262:0x0809, B:267:0x081e, B:268:0x0826, B:270:0x082c, B:272:0x0834, B:274:0x083c, B:284:0x0866, B:288:0x087c, B:292:0x088e, B:296:0x08a0, B:301:0x08b5, B:302:0x08bd, B:304:0x08c3, B:309:0x08d1, B:313:0x08e2, B:317:0x08ee, B:318:0x08f5, B:321:0x0906, B:323:0x0918, B:325:0x0926, B:327:0x0934, B:329:0x094e, B:330:0x097e, B:331:0x0983, B:332:0x0984, B:333:0x0989, B:334:0x098a, B:335:0x098f, B:336:0x0990, B:337:0x0995, B:338:0x0996, B:339:0x099b, B:316:0x08ea, B:312:0x08d9, B:300:0x08ac, B:295:0x0898, B:291:0x0886, B:287:0x0870, B:266:0x0815, B:261:0x0801, B:244:0x07b2, B:239:0x0782, B:235:0x0767, B:231:0x0751, B:226:0x073b, B:221:0x0729, B:216:0x070a), top: B:365:0x0584 }] */
    /* JADX WARN: Code duplicated, block: B:323:0x0918 A[Catch: all -> 0x059f, TryCatch #1 {all -> 0x059f, blocks: (B:184:0x0584, B:185:0x0589, B:187:0x058f, B:190:0x05a2, B:191:0x0665, B:193:0x066b, B:195:0x0677, B:197:0x0684, B:199:0x068e, B:200:0x0696, B:202:0x06a0, B:203:0x06a8, B:205:0x06b2, B:206:0x06ba, B:208:0x06cc, B:210:0x06d9, B:211:0x06f7, B:213:0x06fd, B:217:0x0714, B:222:0x0730, B:227:0x0746, B:232:0x0758, B:236:0x0773, B:240:0x078e, B:245:0x07c2, B:250:0x07d1, B:252:0x07dd, B:258:0x07f7, B:262:0x0809, B:267:0x081e, B:268:0x0826, B:270:0x082c, B:272:0x0834, B:274:0x083c, B:284:0x0866, B:288:0x087c, B:292:0x088e, B:296:0x08a0, B:301:0x08b5, B:302:0x08bd, B:304:0x08c3, B:309:0x08d1, B:313:0x08e2, B:317:0x08ee, B:318:0x08f5, B:321:0x0906, B:323:0x0918, B:325:0x0926, B:327:0x0934, B:329:0x094e, B:330:0x097e, B:331:0x0983, B:332:0x0984, B:333:0x0989, B:334:0x098a, B:335:0x098f, B:336:0x0990, B:337:0x0995, B:338:0x0996, B:339:0x099b, B:316:0x08ea, B:312:0x08d9, B:300:0x08ac, B:295:0x0898, B:291:0x0886, B:287:0x0870, B:266:0x0815, B:261:0x0801, B:244:0x07b2, B:239:0x0782, B:235:0x0767, B:231:0x0751, B:226:0x073b, B:221:0x0729, B:216:0x070a), top: B:365:0x0584 }] */
    /* JADX WARN: Code duplicated, block: B:325:0x0926 A[Catch: all -> 0x059f, TryCatch #1 {all -> 0x059f, blocks: (B:184:0x0584, B:185:0x0589, B:187:0x058f, B:190:0x05a2, B:191:0x0665, B:193:0x066b, B:195:0x0677, B:197:0x0684, B:199:0x068e, B:200:0x0696, B:202:0x06a0, B:203:0x06a8, B:205:0x06b2, B:206:0x06ba, B:208:0x06cc, B:210:0x06d9, B:211:0x06f7, B:213:0x06fd, B:217:0x0714, B:222:0x0730, B:227:0x0746, B:232:0x0758, B:236:0x0773, B:240:0x078e, B:245:0x07c2, B:250:0x07d1, B:252:0x07dd, B:258:0x07f7, B:262:0x0809, B:267:0x081e, B:268:0x0826, B:270:0x082c, B:272:0x0834, B:274:0x083c, B:284:0x0866, B:288:0x087c, B:292:0x088e, B:296:0x08a0, B:301:0x08b5, B:302:0x08bd, B:304:0x08c3, B:309:0x08d1, B:313:0x08e2, B:317:0x08ee, B:318:0x08f5, B:321:0x0906, B:323:0x0918, B:325:0x0926, B:327:0x0934, B:329:0x094e, B:330:0x097e, B:331:0x0983, B:332:0x0984, B:333:0x0989, B:334:0x098a, B:335:0x098f, B:336:0x0990, B:337:0x0995, B:338:0x0996, B:339:0x099b, B:316:0x08ea, B:312:0x08d9, B:300:0x08ac, B:295:0x0898, B:291:0x0886, B:287:0x0870, B:266:0x0815, B:261:0x0801, B:244:0x07b2, B:239:0x0782, B:235:0x0767, B:231:0x0751, B:226:0x073b, B:221:0x0729, B:216:0x070a), top: B:365:0x0584 }] */
    /* JADX WARN: Code duplicated, block: B:327:0x0934 A[Catch: all -> 0x059f, TryCatch #1 {all -> 0x059f, blocks: (B:184:0x0584, B:185:0x0589, B:187:0x058f, B:190:0x05a2, B:191:0x0665, B:193:0x066b, B:195:0x0677, B:197:0x0684, B:199:0x068e, B:200:0x0696, B:202:0x06a0, B:203:0x06a8, B:205:0x06b2, B:206:0x06ba, B:208:0x06cc, B:210:0x06d9, B:211:0x06f7, B:213:0x06fd, B:217:0x0714, B:222:0x0730, B:227:0x0746, B:232:0x0758, B:236:0x0773, B:240:0x078e, B:245:0x07c2, B:250:0x07d1, B:252:0x07dd, B:258:0x07f7, B:262:0x0809, B:267:0x081e, B:268:0x0826, B:270:0x082c, B:272:0x0834, B:274:0x083c, B:284:0x0866, B:288:0x087c, B:292:0x088e, B:296:0x08a0, B:301:0x08b5, B:302:0x08bd, B:304:0x08c3, B:309:0x08d1, B:313:0x08e2, B:317:0x08ee, B:318:0x08f5, B:321:0x0906, B:323:0x0918, B:325:0x0926, B:327:0x0934, B:329:0x094e, B:330:0x097e, B:331:0x0983, B:332:0x0984, B:333:0x0989, B:334:0x098a, B:335:0x098f, B:336:0x0990, B:337:0x0995, B:338:0x0996, B:339:0x099b, B:316:0x08ea, B:312:0x08d9, B:300:0x08ac, B:295:0x0898, B:291:0x0886, B:287:0x0870, B:266:0x0815, B:261:0x0801, B:244:0x07b2, B:239:0x0782, B:235:0x0767, B:231:0x0751, B:226:0x073b, B:221:0x0729, B:216:0x070a), top: B:365:0x0584 }] */
    /* JADX WARN: Code duplicated, block: B:329:0x094e A[Catch: all -> 0x059f, LOOP:7: B:211:0x06f7->B:329:0x094e, LOOP_END, TryCatch #1 {all -> 0x059f, blocks: (B:184:0x0584, B:185:0x0589, B:187:0x058f, B:190:0x05a2, B:191:0x0665, B:193:0x066b, B:195:0x0677, B:197:0x0684, B:199:0x068e, B:200:0x0696, B:202:0x06a0, B:203:0x06a8, B:205:0x06b2, B:206:0x06ba, B:208:0x06cc, B:210:0x06d9, B:211:0x06f7, B:213:0x06fd, B:217:0x0714, B:222:0x0730, B:227:0x0746, B:232:0x0758, B:236:0x0773, B:240:0x078e, B:245:0x07c2, B:250:0x07d1, B:252:0x07dd, B:258:0x07f7, B:262:0x0809, B:267:0x081e, B:268:0x0826, B:270:0x082c, B:272:0x0834, B:274:0x083c, B:284:0x0866, B:288:0x087c, B:292:0x088e, B:296:0x08a0, B:301:0x08b5, B:302:0x08bd, B:304:0x08c3, B:309:0x08d1, B:313:0x08e2, B:317:0x08ee, B:318:0x08f5, B:321:0x0906, B:323:0x0918, B:325:0x0926, B:327:0x0934, B:329:0x094e, B:330:0x097e, B:331:0x0983, B:332:0x0984, B:333:0x0989, B:334:0x098a, B:335:0x098f, B:336:0x0990, B:337:0x0995, B:338:0x0996, B:339:0x099b, B:316:0x08ea, B:312:0x08d9, B:300:0x08ac, B:295:0x0898, B:291:0x0886, B:287:0x0870, B:266:0x0815, B:261:0x0801, B:244:0x07b2, B:239:0x0782, B:235:0x0767, B:231:0x0751, B:226:0x073b, B:221:0x0729, B:216:0x070a), top: B:365:0x0584 }] */
    /* JADX WARN: Code duplicated, block: B:384:0x0996 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:385:0x0990 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:386:0x098a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:387:0x0984 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:388:0x097e A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v0, types: [kotlin.coroutines.Continuation] */
    /* JADX WARN: Type inference failed for: r9v33 */
    /* JADX WARN: Type inference failed for: r9v36 */
    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r2v11 java.lang.Object, still in use, count: 2, list:
          (r2v11 java.lang.Object) from 0x055d: PHI (r2 I:??) = (r2v8 java.lang.Object), (r2v11 java.lang.Object) binds: [B:177:0x055c, B:378:0x055d] A[DONT_GENERATE, DONT_INLINE]
          (r2v11 java.lang.Object) from 0x054f: CHECK_CAST (java.util.Map$Entry) (r2v11 java.lang.Object)
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:93)
        	at jadx.core.dex.visitors.regions.TernaryMod.makeTernaryInsn(TernaryMod.java:132)
        	at jadx.core.dex.visitors.regions.TernaryMod.processRegion(TernaryMod.java:67)
        	at jadx.core.dex.visitors.regions.TernaryMod.enterRegion(TernaryMod.java:50)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:96)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
        	at jadx.core.dex.visitors.regions.TernaryMod.process(TernaryMod.java:36)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.process(IfRegionVisitor.java:44)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.visit(IfRegionVisitor.java:30)
        */
    @Override // kotlin.jvm.functions.Function1
    public final java.lang.Object invoke(java.lang.Object r65) throws java.lang.Exception {
        /*
            Method dump skipped, instruction units count: 2708
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qks.invoke(java.lang.Object):java.lang.Object");
    }
}
