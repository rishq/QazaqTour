package defpackage;

import android.content.res.Resources;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes4.dex */
public final class vos implements Function0 {
    public final /* synthetic */ byte b;
    public final String c;
    public final Object d;
    public final Object e;
    public final Object f;

    public vos(ur20 ur20Var, trw trwVar, nr20 nr20Var, String str) {
        this.b = (byte) 4;
        this.e = ur20Var;
        this.d = trwVar;
        this.f = nr20Var;
        this.c = str;
    }

    /* JADX WARN: Code duplicated, block: B:44:0x0121  */
    /* JADX WARN: Code duplicated, block: B:46:0x0125  */
    /* JADX WARN: Code duplicated, block: B:47:0x0138  */
    /* JADX WARN: Code duplicated, block: B:64:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:66:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:67:0x01bd  */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() throws NoSuchFieldException {
        Object p59Var;
        Object y49Var;
        byte b = this.b;
        String str = this.c;
        Object obj = this.f;
        Object obj2 = this.d;
        Object obj3 = this.e;
        switch (b) {
            case 0:
                cfh cfhVar = (cfh) obj2;
                ikr ikrVar = (ikr) obj;
                String str2 = (String) obj3;
                Regex regex = cfh.b;
                String str3 = this.c;
                alk alkVarE = regex.e(str3);
                if (alkVarE != null) {
                    return cfhVar.I(Integer.parseInt((String) ((ykk) alkVarE.b()).get(1)), str3);
                }
                if (cfhVar instanceof ieh) {
                    ieh iehVar = (ieh) cfhVar;
                    if (iehVar.c.getAnnotation(Metadata.class) == null) {
                        try {
                            Field fieldL = cfhVar.L(ikrVar.getName());
                            if (Modifier.isStatic(fieldL.getModifiers())) {
                                return new l6h(cfhVar, fieldL, ikrVar.getBoundReceiver(), beh.k);
                            }
                        } catch (Exception unused) {
                            if (str3.equals("getEntries()Lkotlin/enums/EnumEntries;")) {
                                p59Var = new r5h(iehVar);
                            }
                            return p59Var;
                        }
                        if (cfhVar instanceof tfh) {
                            p59Var = new kmh(cfhVar, str3, ikrVar.getBoundReceiver(), cfhVar.N(str2, str3), beh.k);
                        } else {
                            p59Var = new p59(cfhVar, str2, str3, ikrVar.getBoundReceiver());
                        }
                    } else if (cfhVar instanceof tfh) {
                        p59Var = new kmh(cfhVar, str3, ikrVar.getBoundReceiver(), cfhVar.N(str2, str3), beh.k);
                    } else {
                        p59Var = new p59(cfhVar, str2, str3, ikrVar.getBoundReceiver());
                    }
                } else if (cfhVar instanceof tfh) {
                    p59Var = new kmh(cfhVar, str3, ikrVar.getBoundReceiver(), cfhVar.N(str2, str3), beh.k);
                } else {
                    p59Var = new p59(cfhVar, str2, str3, ikrVar.getBoundReceiver());
                }
                return p59Var;
            case 1:
                cfh cfhVar2 = (cfh) obj2;
                hhl hhlVar = (hhl) obj;
                String str4 = (String) obj3;
                Regex regex2 = cfh.b;
                String str5 = this.c;
                alk alkVarE2 = regex2.e(str5);
                if (alkVarE2 != null) {
                    return cfhVar2.I(Integer.parseInt((String) ((ykk) alkVarE2.b()).get(1)), str5);
                }
                if ((cfhVar2 instanceof ieh) && ((ieh) cfhVar2).c.getAnnotation(Metadata.class) == null) {
                    Field fieldL2 = cfhVar2.L(hhlVar.getName());
                    if (Modifier.isStatic(fieldL2.getModifiers())) {
                        y49Var = new c6h(cfhVar2, fieldL2, hhlVar.getBoundReceiver(), beh.k);
                    } else {
                        if (cfhVar2 instanceof tfh) {
                            return new ulh(cfhVar2, str5, hhlVar.getBoundReceiver(), cfhVar2.N(str4, str5), beh.k);
                        }
                        y49Var = new y49(cfhVar2, str4, str5, hhlVar.getBoundReceiver());
                    }
                } else {
                    if (cfhVar2 instanceof tfh) {
                        return new ulh(cfhVar2, str5, hhlVar.getBoundReceiver(), cfhVar2.N(str4, str5), beh.k);
                    }
                    y49Var = new y49(cfhVar2, str4, str5, hhlVar.getBoundReceiver());
                }
                return y49Var;
            case 2:
                cfh cfhVar3 = (cfh) obj2;
                String str6 = (String) obj3;
                kkr kkrVar = (kkr) obj;
                if (cfhVar3 instanceof tfh) {
                    return new nmh(cfhVar3, str6, kkrVar.getBoundReceiver(), cfhVar3.N(str, str6), beh.k);
                }
                return new s59(cfhVar3, str, str6, kkrVar.getBoundReceiver());
            case 3:
                cfh cfhVar4 = (cfh) obj2;
                String str7 = (String) obj3;
                jhl jhlVar = (jhl) obj;
                if (cfhVar4 instanceof tfh) {
                    return new wlh(cfhVar4, str7, jhlVar.getBoundReceiver(), cfhVar4.N(str, str7), beh.k);
                }
                return new a59(cfhVar4, str, str7, jhlVar.getBoundReceiver());
            default:
                ur20 ur20Var = (ur20) obj3;
                boolean z = ur20Var.f;
                tr20 tr20Var = ur20Var.b;
                if (z) {
                    trw trwVar = (trw) obj2;
                    if (trwVar != null) {
                        ((ou8) trwVar).a();
                    }
                    String str8 = tr20Var.b;
                    nr20 nr20Var = (nr20) obj;
                    long j = tr20Var.a;
                    String str9 = !StringsKt.T(str8) ? str8 : null;
                    String str10 = str9 == null ? str : str9;
                    String str11 = tr20Var.c;
                    vie vieVar = tr20Var.d;
                    Locale locale = Resources.getSystem().getConfiguration().getLocales().get(0);
                    locale.getClass();
                    String languageTag = locale.toLanguageTag();
                    languageTag.getClass();
                    g50 g50Var = tr20Var.g;
                    Boolean bool = tr20Var.h;
                    nr20Var.H(new ev20(j, str10, str11, vieVar, languageTag, g50Var, Boolean.valueOf(bool != null ? bool.booleanValue() : true), tr20Var.i, !StringsKt.T(str8)), ur20Var.a);
                }
                return Unit.a;
        }
    }

    public /* synthetic */ vos(cfh cfhVar, String str, String str2, okr okrVar, byte b) {
        this.b = b;
        this.d = cfhVar;
        this.c = str;
        this.e = str2;
        this.f = okrVar;
    }

    public /* synthetic */ vos(String str, cfh cfhVar, okr okrVar, String str2, byte b) {
        this.b = b;
        this.c = str;
        this.d = cfhVar;
        this.f = okrVar;
        this.e = str2;
    }
}
