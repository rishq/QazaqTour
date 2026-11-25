package defpackage;

import java.time.ZoneId;
import java.time.ZoneOffset;
import java.time.ZonedDateTime;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class jl00 extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public /* synthetic */ Object i;
    public final /* synthetic */ vok j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ jl00(vok vokVar, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = vokVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.h) {
            case 0:
                jl00 jl00Var = new jl00(this.j, continuation, (byte) 0);
                jl00Var.i = obj;
                return jl00Var;
            default:
                jl00 jl00Var2 = new jl00(this.j, continuation, (byte) 1);
                jl00Var2.i = obj;
                return jl00Var2;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.h) {
            case 0:
                return ((jl00) create((mgy) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            default:
                return ((jl00) create((qn00) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }
    }

    /* JADX WARN: Code duplicated, block: B:45:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:48:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:50:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:53:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:55:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:58:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:60:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:61:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:63:0x0105  */
    /* JADX WARN: Code duplicated, block: B:66:0x010b  */
    /* JADX WARN: Code duplicated, block: B:67:0x0119  */
    /* JADX WARN: Code duplicated, block: B:70:0x011f  */
    /* JADX WARN: Code duplicated, block: B:71:0x012d  */
    /* JADX WARN: Code duplicated, block: B:74:0x0133  */
    /* JADX WARN: Code duplicated, block: B:76:0x0137  */
    /* JADX WARN: Code duplicated, block: B:78:0x0142  */
    /* JADX WARN: Code duplicated, block: B:79:0x0147  */
    /* JADX WARN: Code duplicated, block: B:80:0x014a  */
    /* JADX WARN: Code duplicated, block: B:81:0x014d  */
    /* JADX WARN: Code duplicated, block: B:82:0x0150  */
    /* JADX WARN: Code duplicated, block: B:83:0x0153  */
    /* JADX WARN: Code duplicated, block: B:84:0x0156  */
    /* JADX WARN: Code duplicated, block: B:85:0x0159  */
    /* JADX WARN: Code duplicated, block: B:86:0x015c  */
    /* JADX WARN: Code duplicated, block: B:87:0x015f  */
    /* JADX WARN: Code duplicated, block: B:88:0x0162  */
    /* JADX WARN: Code duplicated, block: B:89:0x0165  */
    /* JADX WARN: Code duplicated, block: B:90:0x0168  */
    /* JADX WARN: Code duplicated, block: B:91:0x016b  */
    /* JADX WARN: Code duplicated, block: B:92:0x016e  */
    /* JADX WARN: Code duplicated, block: B:93:0x0171  */
    /* JADX WARN: Code duplicated, block: B:94:0x0174  */
    /* JADX WARN: Code duplicated, block: B:95:0x0177  */
    /* JADX WARN: Code duplicated, block: B:98:0x017d  */
    /* JADX WARN: Code duplicated, block: B:99:0x0188  */
    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        py20 py20Var;
        int i;
        ub10 mc4Var;
        int i2;
        ub10 mc4Var2;
        Integer num;
        ub10 ub10Var;
        String str;
        ZonedDateTime zonedDateTime;
        String str2;
        ZonedDateTime zonedDateTime2;
        gn00 gn00Var;
        en00 en00Var;
        vx20 vx20Var;
        Integer num2;
        jy20 jy20Var;
        int iIntValue;
        ub10 mc4Var3;
        a58 a58Var;
        byte b = this.h;
        vok vokVar = this.j;
        int i3 = 0;
        switch (b) {
            case 0:
                mgy mgyVar = (mgy) this.i;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                boolean z = vokVar == vok.Imperial;
                mgyVar.getClass();
                long j = mgyVar.a;
                g330 g330Var = mgyVar.e;
                ZoneId zoneIdOfOffset = ZoneId.ofOffset("UTC", ZoneOffset.ofTotalSeconds((int) mgyVar.b));
                zoneIdOfOffset.getClass();
                lgy lgyVar = mgyVar.c;
                fgy fgyVar = new fgy(lgyVar.a, lgyVar.c, lgyVar.b, lgyVar.d);
                List list = mgyVar.d;
                ArrayList arrayList = new ArrayList(jz4.q(10, list));
                for (Object obj2 : list) {
                    int i4 = i3 + 1;
                    if (i3 < 0) {
                        iz4.p();
                        throw null;
                    }
                    arrayList.add(iio.a((jgo) obj2, i3));
                    i3 = i4;
                }
                return new ggy(j, zoneIdOfOffset, fgyVar, arrayList, iio.c(g330Var.a, z), iio.b(g330Var.b));
            default:
                qn00 qn00Var = (qn00) this.i;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                boolean z2 = vokVar == vok.Imperial;
                qn00Var.getClass();
                long j2 = qn00Var.a;
                long j3 = qn00Var.b;
                pn00 pn00Var = qn00Var.d;
                List list2 = qn00Var.c;
                ArrayList arrayList2 = new ArrayList(jz4.q(10, list2));
                int i5 = 0;
                for (Object obj3 : list2) {
                    int i6 = i5 + 1;
                    if (i5 < 0) {
                        iz4.p();
                        throw null;
                    }
                    ln00 ln00Var = (ln00) obj3;
                    switch (ry20.a[ln00Var.a.ordinal()]) {
                        case 1:
                            a58Var = a58.Monday;
                            break;
                        case 2:
                            a58Var = a58.Tuesday;
                            break;
                        case 3:
                            a58Var = a58.Wednesday;
                            break;
                        case 4:
                            a58Var = a58.Thursday;
                            break;
                        case 5:
                            a58Var = a58.Friday;
                            break;
                        case 6:
                            a58Var = a58.Saturday;
                            break;
                        case 7:
                            a58Var = a58.Sunday;
                            break;
                        default:
                            k530.a();
                            return null;
                    }
                    arrayList2.add(new b58(a58Var, ln00Var.b, i5, ln00Var.c, ln00Var.d));
                    i5 = i6;
                }
                wx20 wx20Var = null;
                int i7 = pn00Var.a;
                String str3 = pn00Var.b;
                nn00 nn00Var = pn00Var.c;
                if (nn00Var == null) {
                    py20Var = py20.DayClear;
                    py20 py20Var2 = py20Var;
                    i = pn00Var.d;
                    if (z2) {
                        mc4Var = new o9c(i);
                    } else {
                        mc4Var = new mc4(i);
                    }
                    ub10 ub10Var2 = mc4Var;
                    i2 = pn00Var.e;
                    if (z2) {
                        mc4Var2 = new o9c(i2);
                    } else {
                        mc4Var2 = new mc4(i2);
                    }
                    ub10 ub10Var3 = mc4Var2;
                    num = pn00Var.h;
                    if (num != null) {
                        iIntValue = num.intValue();
                        if (z2) {
                            mc4Var3 = new o9c(iIntValue);
                        } else {
                            mc4Var3 = new mc4(iIntValue);
                        }
                        ub10Var = mc4Var3;
                    } else {
                        ub10Var = null;
                    }
                    str = pn00Var.f;
                    if (str != null) {
                        ZonedDateTime zonedDateTimePlusSeconds = ZonedDateTime.parse(str).plusSeconds(j3);
                        zonedDateTimePlusSeconds.getClass();
                        zonedDateTime = zonedDateTimePlusSeconds;
                    } else {
                        zonedDateTime = null;
                    }
                    str2 = pn00Var.g;
                    if (str2 != null) {
                        ZonedDateTime zonedDateTimePlusSeconds2 = ZonedDateTime.parse(str2).plusSeconds(j3);
                        zonedDateTimePlusSeconds2.getClass();
                        zonedDateTime2 = zonedDateTimePlusSeconds2;
                    } else {
                        zonedDateTime2 = null;
                    }
                    gn00Var = qn00Var.e;
                    if (gn00Var != null) {
                        en00Var = gn00Var.a;
                        if (en00Var != null) {
                            switch (ry20.c[en00Var.ordinal()]) {
                                case 1:
                                    vx20Var = vx20.MosquitoModerate;
                                    break;
                                case 2:
                                    vx20Var = vx20.MosquitoHigh;
                                    break;
                                case 3:
                                    vx20Var = vx20.MosquitoVeryHigh;
                                    break;
                                case 4:
                                    vx20Var = vx20.AirQualityPoor;
                                    break;
                                case 5:
                                    vx20Var = vx20.AirQualityVeryPoor;
                                    break;
                                case 6:
                                    vx20Var = vx20.AirQualityExtremelyPoor;
                                    break;
                                case 7:
                                    vx20Var = vx20.HeatExcessiveWarning;
                                    break;
                                case 8:
                                    vx20Var = vx20.HeatExcessiveWatch;
                                    break;
                                case 9:
                                    vx20Var = vx20.HeatAdvisory;
                                    break;
                                case 10:
                                    vx20Var = vx20.RainSevere;
                                    break;
                                case 11:
                                    vx20Var = vx20.RainExtreme;
                                    break;
                                case 12:
                                    vx20Var = vx20.SnowExtreme;
                                    break;
                                case 13:
                                    vx20Var = vx20.WindHigh;
                                    break;
                                case 14:
                                    vx20Var = vx20.WindSevere;
                                    break;
                                case 15:
                                    vx20Var = vx20.WindExtreme;
                                    break;
                                case 16:
                                    vx20Var = vx20.ThunderstormsSevere;
                                    break;
                                default:
                                    k530.a();
                                    break;
                            }
                        } else {
                            vx20Var = null;
                        }
                        num2 = gn00Var.b;
                        if (num2 != null) {
                            jy20Var = new jy20(num2.intValue());
                        } else {
                            jy20Var = null;
                        }
                        wx20Var = new wx20(vx20Var, jy20Var, gn00Var.c);
                    }
                    return new qy20(j2, arrayList2, i7, str3, py20Var2, ub10Var2, ub10Var3, ub10Var, zonedDateTime, zonedDateTime2, wx20Var, qn00Var.b, pn00Var.i);
                }
                int i8 = ry20.b[nn00Var.ordinal()];
                if (i8 == 1) {
                    py20Var = py20.NightClear;
                } else if (i8 == 2) {
                    py20Var = py20.DayClear;
                } else if (i8 == 3) {
                    py20Var = py20.DayRainy;
                } else if (i8 == 4) {
                    py20Var = py20.NightRainy;
                } else {
                    k530.a();
                }
                if (py20Var == null) {
                    py20Var = py20.DayClear;
                }
                py20 py20Var3 = py20Var;
                i = pn00Var.d;
                if (z2) {
                    mc4Var = new o9c(i);
                } else {
                    mc4Var = new mc4(i);
                }
                ub10 ub10Var4 = mc4Var;
                i2 = pn00Var.e;
                if (z2) {
                    mc4Var2 = new o9c(i2);
                } else {
                    mc4Var2 = new mc4(i2);
                }
                ub10 ub10Var5 = mc4Var2;
                num = pn00Var.h;
                if (num != null) {
                    iIntValue = num.intValue();
                    if (z2) {
                        mc4Var3 = new o9c(iIntValue);
                    } else {
                        mc4Var3 = new mc4(iIntValue);
                    }
                    ub10Var = mc4Var3;
                } else {
                    ub10Var = null;
                }
                str = pn00Var.f;
                if (str != null) {
                    ZonedDateTime zonedDateTimePlusSeconds3 = ZonedDateTime.parse(str).plusSeconds(j3);
                    zonedDateTimePlusSeconds3.getClass();
                    zonedDateTime = zonedDateTimePlusSeconds3;
                } else {
                    zonedDateTime = null;
                }
                str2 = pn00Var.g;
                if (str2 != null) {
                    ZonedDateTime zonedDateTimePlusSeconds4 = ZonedDateTime.parse(str2).plusSeconds(j3);
                    zonedDateTimePlusSeconds4.getClass();
                    zonedDateTime2 = zonedDateTimePlusSeconds4;
                } else {
                    zonedDateTime2 = null;
                }
                gn00Var = qn00Var.e;
                if (gn00Var != null) {
                    en00Var = gn00Var.a;
                    if (en00Var != null) {
                        switch (ry20.c[en00Var.ordinal()]) {
                            case 1:
                                vx20Var = vx20.MosquitoModerate;
                                break;
                            case 2:
                                vx20Var = vx20.MosquitoHigh;
                                break;
                            case 3:
                                vx20Var = vx20.MosquitoVeryHigh;
                                break;
                            case 4:
                                vx20Var = vx20.AirQualityPoor;
                                break;
                            case 5:
                                vx20Var = vx20.AirQualityVeryPoor;
                                break;
                            case 6:
                                vx20Var = vx20.AirQualityExtremelyPoor;
                                break;
                            case 7:
                                vx20Var = vx20.HeatExcessiveWarning;
                                break;
                            case 8:
                                vx20Var = vx20.HeatExcessiveWatch;
                                break;
                            case 9:
                                vx20Var = vx20.HeatAdvisory;
                                break;
                            case 10:
                                vx20Var = vx20.RainSevere;
                                break;
                            case 11:
                                vx20Var = vx20.RainExtreme;
                                break;
                            case 12:
                                vx20Var = vx20.SnowExtreme;
                                break;
                            case 13:
                                vx20Var = vx20.WindHigh;
                                break;
                            case 14:
                                vx20Var = vx20.WindSevere;
                                break;
                            case 15:
                                vx20Var = vx20.WindExtreme;
                                break;
                            case 16:
                                vx20Var = vx20.ThunderstormsSevere;
                                break;
                            default:
                                k530.a();
                                break;
                        }
                    } else {
                        vx20Var = null;
                    }
                    num2 = gn00Var.b;
                    if (num2 != null) {
                        jy20Var = new jy20(num2.intValue());
                    } else {
                        jy20Var = null;
                    }
                    wx20Var = new wx20(vx20Var, jy20Var, gn00Var.c);
                }
                return new qy20(j2, arrayList2, i7, str3, py20Var3, ub10Var4, ub10Var5, ub10Var, zonedDateTime, zonedDateTime2, wx20Var, qn00Var.b, pn00Var.i);
                return null;
        }
    }
}
