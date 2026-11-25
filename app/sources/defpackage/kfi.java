package defpackage;

import ch.qos.logback.classic.Level;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.a;
import kotlin.coroutines.Continuation;
import kotlin.text.StringsKt;
import kotlin.text.c;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class kfi implements oj8 {
    public final /* synthetic */ byte a = 1;
    public final s9 b;
    public final List c;
    public final Map d;
    public final List e;
    public final Object f;

    public kfi(ebk ebkVar, s9 s9Var) {
        ebkVar.getClass();
        s9Var.getClass();
        this.f = ebkVar;
        this.b = s9Var;
        this.c = wv7.F(this, new m710((byte) 14));
        si8 si8Var = new si8();
        si8Var.a("showMemory", "Whether to show the recap.", wq60.q(si8Var));
        si8Var.a(IntegerTokenConverter.CONVERTER_KEY, "Hash value for a tagalong recording", oi8.a);
        Unit unit = Unit.a;
        this.d = sjk.m(si8Var.a);
        this.e = iz4.j("https://alpha.mostpaths.com/explore/recording/afternoon-hike-android-alpha-build-ad554d8?p=-1&sh=jswuur", "https://alpha.mostpaths.com/explore/recording/testing-2-0d7f901?p=-1&sh=rbxewk");
    }

    public static void d(vei veiVar, b40 b40Var, ji8 ji8Var) {
        tcs tcsVarA = jcs.a(tcs.Companion, b40Var.getRemoteId(), b40Var.getLocalId());
        String strB = ji8Var.b("showMemory");
        Boolean boolO0 = strB != null ? StringsKt.o0(strB) : null;
        veiVar.add(new etl(tcsVarA, false, false, boolO0 != null ? boolO0.booleanValue() : false, ji8Var.b(IntegerTokenConverter.CONVERTER_KEY), pjf.T(ji8Var, "recordingSlug")));
    }

    /* JADX WARN: Code duplicated, block: B:9:0x001b  */
    @Override // defpackage.oj8
    public final Object a(ji8 ji8Var, Continuation continuation) {
        fc10 fc10Var;
        wq10 user;
        switch (this.a) {
            case 0:
                String strB = ji8Var.b("listSlug");
                if (strB != null && strB.length() != 0) {
                    String strB2 = ji8Var.b(IntegerTokenConverter.CONVERTER_KEY);
                    if (strB2 == null) {
                        strB2 = "";
                    }
                    if (strB2.length() > 0) {
                        String strB3 = ji8Var.b(IntegerTokenConverter.CONVERTER_KEY);
                        return new rol(iz4.j(new srl(null, ezf.Default, kib.INSTANCE, false), new jul(new ns10(strB, strB3 != null ? strB3 : ""))));
                    }
                }
                if (strB != null && strB.length() != 0) {
                    return e(strB, (yk6) continuation);
                }
                k530.f("Unrecognized list pattern");
                return null;
            default:
                if (continuation instanceof fc10) {
                    fc10Var = (fc10) continuation;
                    int i = fc10Var.k;
                    if ((i & Level.ALL_INT) != 0) {
                        fc10Var.k = i - Level.ALL_INT;
                    } else {
                        fc10Var = new fc10(this, (yk6) continuation);
                    }
                } else {
                    fc10Var = new fc10(this, (yk6) continuation);
                }
                Object objB0 = fc10Var.i;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                int i2 = fc10Var.k;
                if (i2 == 0) {
                    hzg.W(objB0);
                    ebk ebkVar = (ebk) this.f;
                    String strT = pjf.T(ji8Var, "recordingSlug");
                    fc10Var.h = ji8Var;
                    fc10Var.k = 1;
                    objB0 = ((sfk) ebkVar).b0(strT, fc10Var);
                    if (objB0 == vo6Var) {
                        return vo6Var;
                    }
                } else {
                    if (i2 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ji8Var = fc10Var.h;
                    hzg.W(objB0);
                }
                ibk ibkVar = (ibk) objB0;
                boolean z = ibkVar instanceof hbk;
                b40 b40Var = z ? ((hbk) ibkVar).a : null;
                if (b40Var == null) {
                    b40Var = null;
                }
                b40 b40Var2 = z ? ((hbk) ibkVar).a : null;
                Long l = (b40Var2 == null || (user = b40Var2.getUser()) == null) ? null : new Long(user.getRemoteId());
                if (b40Var == null || l == null) {
                    k530.f("Cannot resolve Map or userId so cannot build valid NavStack!");
                    return null;
                }
                ws10 ws10Var = this.b.a.k;
                ws10Var.getClass();
                long jP = ws10Var.p();
                vei veiVarB = a.b();
                boolean z2 = jP == l.longValue();
                if (z2) {
                    boolean zN = c.n(b40Var.getPresentationType(), "track", true);
                    if (zN) {
                        veiVarB.add(new drl(sb5.INSTANCE, null));
                        d(veiVarB, b40Var, ji8Var);
                    } else {
                        if (zN) {
                            k530.a();
                            return null;
                        }
                        if (b40Var.getRoutes().isEmpty()) {
                            veiVarB.add(new itl(qnl.DownloadedMaps, null));
                            isl islVar = ksl.Companion;
                            long remoteId = b40Var.getRemoteId();
                            islVar.getClass();
                            veiVarB.add(new ksl(jsl.MAP_LOADED, null, mm0.DeepLinked, null, Long.valueOf(remoteId)));
                        } else {
                            veiVarB.add(new itl(qnl.Lists, new fzi(true, jP)));
                            veiVarB.add(new krl(Long.valueOf(b40Var.getLocalId()), Long.valueOf(b40Var.getRemoteId()), v77.Default, qd0.DeepLink));
                        }
                    }
                } else {
                    if (z2) {
                        k530.a();
                        return null;
                    }
                    veiVarB.add(new btl(l, jer.Activities, null));
                    if (b40Var.getRoutes().isEmpty()) {
                        d(veiVarB, b40Var, ji8Var);
                    } else {
                        veiVarB.add(new krl(Long.valueOf(b40Var.getLocalId()), Long.valueOf(b40Var.getRemoteId()), v77.Default, qd0.DeepLink));
                    }
                }
                return new rol(a.a(veiVarB));
        }
    }

    @Override // defpackage.oj8
    public final List b() {
        switch (this.a) {
            case 0:
                break;
        }
        return this.e;
    }

    @Override // defpackage.oj8
    public final List c() {
        switch (this.a) {
            case 0:
                break;
        }
        return this.c;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public Object e(String str, yk6 yk6Var) {
        jfi jfiVar;
        String str2;
        long j;
        if (yk6Var instanceof jfi) {
            jfiVar = (jfi) yk6Var;
            int i = jfiVar.l;
            if ((i & Level.ALL_INT) != 0) {
                jfiVar.l = i - Level.ALL_INT;
            } else {
                jfiVar = new jfi(this, yk6Var);
            }
        } else {
            jfiVar = new jfi(this, yk6Var);
        }
        Object objA = jfiVar.j;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = jfiVar.l;
        if (i2 == 0) {
            hzg.W(objA);
            ws10 ws10Var = this.b.a.k;
            ws10Var.getClass();
            long jP = ws10Var.p();
            jni jniVar = (jni) this.f;
            jfiVar.h = str;
            jfiVar.i = jP;
            jfiVar.l = 1;
            objA = ((o0j) jniVar).a(str, jfiVar);
            if (objA == vo6Var) {
                return vo6Var;
            }
            str2 = str;
            j = jP;
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j = jfiVar.i;
            String str3 = jfiVar.h;
            hzg.W(objA);
            str2 = str3;
        }
        j020 j020Var = (j020) objA;
        if (j020Var != null) {
            return new rol(iz4.j(new srl(null, ezf.Default, kib.INSTANCE, false), new jul(new qs10(new kzi(j020Var.a(), j == j020Var.a(), j020Var.e(), j020Var.b(), "", str2)))));
        }
        k530.l(rr4.l("Cannot resolve list slug ", str2));
        return null;
    }

    @Override // defpackage.oj8
    public final String getName() {
        switch (this.a) {
            case 0:
                return "ListDeepLinkStrategy";
            default:
                return "UniversalRecordingStrategy";
        }
    }

    @Override // defpackage.oj8
    public final Map getParameters() {
        switch (this.a) {
            case 0:
                break;
        }
        return this.d;
    }

    public kfi(s9 s9Var, jni jniVar) {
        s9Var.getClass();
        jniVar.getClass();
        this.b = s9Var;
        this.f = jniVar;
        this.c = wv7.F(this, new y5i((byte) 2));
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(IntegerTokenConverter.CONVERTER_KEY, new ri8(oi8.a, "Collaborative list invite code", true));
        Unit unit = Unit.a;
        this.d = sjk.m(linkedHashMap);
        this.e = iz4.j("alltrails://list/my-favorite-hikes", "alltrails://lists/my-favorite-hikes?i=invite456", "https://www.alltrails.com/list/my-favorite-hikes", "https://www.alltrails.com/lists/my-favorite-hikes?i=invite456");
    }
}
