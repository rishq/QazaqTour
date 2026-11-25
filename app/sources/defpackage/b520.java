package defpackage;

import ch.qos.logback.classic.Level;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.a;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class b520 implements oj8 {
    public final u620 a;
    public final s9 b;
    public final Map c;

    public b520(u620 u620Var, s9 s9Var) {
        u620Var.getClass();
        s9Var.getClass();
        this.a = u620Var;
        this.b = s9Var;
        si8 si8Var = new si8();
        si8Var.a("showMemory", "Whether to show the recap.", wq60.q(si8Var));
        si8Var.a("showCrop", "Whether to show the crop screen.", wq60.q(si8Var));
        Unit unit = Unit.a;
        this.c = sjk.m(si8Var.a);
    }

    public static etl d(pcs pcsVar, ji8 ji8Var) {
        String str = (String) ji8Var.c.get("showMemory");
        return new etl(pcsVar, false, false, str != null ? Boolean.parseBoolean(str) : false, null, null);
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0067  */
    /* JADX WARN: Code duplicated, block: B:28:0x007d  */
    /* JADX WARN: Code duplicated, block: B:29:0x007f  */
    /* JADX WARN: Code duplicated, block: B:32:0x0084  */
    /* JADX WARN: Code duplicated, block: B:34:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:36:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:39:0x00ce A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:40:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:42:0x0101  */
    /* JADX WARN: Code duplicated, block: B:44:0x0105  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.oj8
    public final Object a(ji8 ji8Var, Continuation continuation) {
        a520 a520Var;
        Long l;
        long jLongValue;
        ws10 ws10Var;
        boolean z;
        pcs pcsVar;
        vei veiVarB;
        String str;
        if (continuation instanceof a520) {
            a520Var = (a520) continuation;
            int i = a520Var.k;
            if ((i & Level.ALL_INT) != 0) {
                a520Var.k = i - Level.ALL_INT;
            } else {
                a520Var = new a520(this, (yk6) continuation);
            }
        } else {
            a520Var = new a520(this, (yk6) continuation);
        }
        Object objA0 = a520Var.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = a520Var.k;
        if (i2 == 0) {
            hzg.W(objA0);
            String str2 = (String) ji8Var.b.get("userId");
            if (str2 != null) {
                jLongValue = Long.parseLong(str2);
            } else {
                String str3 = (String) ji8Var.b.get("userSlug");
                if (str3 != null) {
                    a520Var.h = ji8Var;
                    a520Var.k = 1;
                    objA0 = ((ba20) this.a).a0(str3, a520Var);
                    if (objA0 == vo6Var) {
                        return vo6Var;
                    }
                } else {
                    l = null;
                }
                if (l != null) {
                    k530.l(rr4.l("Cannot determine userId from slug ", (String) ji8Var.b.get("userSlug")));
                    return null;
                }
                jLongValue = l.longValue();
            }
            ws10Var = this.b.a.k;
            ws10Var.getClass();
            if (ws10Var.p() == jLongValue) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                if (!z) {
                    return new rol(w52.X(new oul[]{new btl(Long.valueOf(jLongValue), jer.Activities, null), d(new pcs(Long.parseLong((String) sjk.c("recordingId", ji8Var.b))), ji8Var)}));
                }
                k530.a();
                return null;
            }
            pcsVar = new pcs(Long.parseLong((String) sjk.c("recordingId", ji8Var.b)));
            veiVarB = a.b();
            veiVarB.add(new drl(sb5.INSTANCE, null));
            veiVarB.add(d(pcsVar, ji8Var));
            str = (String) ji8Var.c.get("showCrop");
            if (str != null ? Boolean.parseBoolean(str) : false) {
                veiVarB.add(new hrl(pcsVar));
            }
            return new rol(a.a(veiVarB));
        }
        if (i2 != 1) {
            k530.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ji8Var = a520Var.h;
        hzg.W(objA0);
        l = (Long) objA0;
        if (l != null) {
            k530.l(rr4.l("Cannot determine userId from slug ", (String) ji8Var.b.get("userSlug")));
            return null;
        }
        jLongValue = l.longValue();
        ws10Var = this.b.a.k;
        ws10Var.getClass();
        if (ws10Var.p() == jLongValue) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            if (!z) {
                return new rol(w52.X(new oul[]{new btl(Long.valueOf(jLongValue), jer.Activities, null), d(new pcs(Long.parseLong((String) sjk.c("recordingId", ji8Var.b))), ji8Var)}));
            }
            k530.a();
            return null;
        }
        pcsVar = new pcs(Long.parseLong((String) sjk.c("recordingId", ji8Var.b)));
        veiVarB = a.b();
        veiVarB.add(new drl(sb5.INSTANCE, null));
        veiVarB.add(d(pcsVar, ji8Var));
        str = (String) ji8Var.c.get("showCrop");
        if (str != null ? Boolean.parseBoolean(str) : false) {
            veiVarB.add(new hrl(pcsVar));
        }
        return new rol(a.a(veiVarB));
    }

    @Override // defpackage.oj8
    public final List c() {
        return wv7.F(this, new pu10((byte) 6));
    }

    @Override // defpackage.oj8
    public final String getName() {
        return "UserRecordingStrategy";
    }

    @Override // defpackage.oj8
    public final Map getParameters() {
        return this.c;
    }
}
