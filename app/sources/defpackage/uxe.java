package defpackage;

import com.alltrails.alltrails.R;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class uxe extends lwx implements c4e {
    public /* synthetic */ List h;
    public /* synthetic */ Map i;
    public /* synthetic */ Map j;
    public /* synthetic */ List k;
    public final /* synthetic */ vxe l;
    public final /* synthetic */ List m;
    public final /* synthetic */ e60 n;
    public final /* synthetic */ l22 o;
    public final /* synthetic */ w6v p;
    public final /* synthetic */ boolean q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uxe(vxe vxeVar, List list, e60 e60Var, l22 l22Var, w6v w6vVar, boolean z, Continuation continuation) {
        super(5, continuation);
        this.l = vxeVar;
        this.m = list;
        this.n = e60Var;
        this.o = l22Var;
        this.p = w6vVar;
        this.q = z;
    }

    @Override // defpackage.c4e
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        w6v w6vVar = this.p;
        boolean z = this.q;
        uxe uxeVar = new uxe(this.l, this.m, this.n, this.o, w6vVar, z, (Continuation) obj5);
        uxeVar.h = (List) obj;
        uxeVar.i = (Map) obj2;
        uxeVar.j = (Map) obj3;
        uxeVar.k = (List) obj4;
        return uxeVar.invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x022e  */
    /* JADX WARN: Code duplicated, block: B:101:0x0230  */
    /* JADX WARN: Code duplicated, block: B:105:0x023f  */
    /* JADX WARN: Code duplicated, block: B:107:0x0242  */
    /* JADX WARN: Code duplicated, block: B:110:0x024a  */
    /* JADX WARN: Code duplicated, block: B:111:0x0258  */
    /* JADX WARN: Code duplicated, block: B:114:0x02b4  */
    /* JADX WARN: Code duplicated, block: B:115:0x02be  */
    /* JADX WARN: Code duplicated, block: B:118:0x02d3  */
    /* JADX WARN: Code duplicated, block: B:119:0x02e5  */
    /* JADX WARN: Code duplicated, block: B:122:0x0307  */
    /* JADX WARN: Code duplicated, block: B:123:0x031d  */
    /* JADX WARN: Code duplicated, block: B:126:0x0331  */
    /* JADX WARN: Code duplicated, block: B:127:0x0337  */
    /* JADX WARN: Code duplicated, block: B:130:0x0342  */
    /* JADX WARN: Code duplicated, block: B:131:0x0345  */
    /* JADX WARN: Code duplicated, block: B:136:0x020e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:51:0x0137  */
    /* JADX WARN: Code duplicated, block: B:52:0x013a  */
    /* JADX WARN: Code duplicated, block: B:55:0x0154  */
    /* JADX WARN: Code duplicated, block: B:57:0x015b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:58:0x015d  */
    /* JADX WARN: Code duplicated, block: B:59:0x0162  */
    /* JADX WARN: Code duplicated, block: B:62:0x017f  */
    /* JADX WARN: Code duplicated, block: B:63:0x0184  */
    /* JADX WARN: Code duplicated, block: B:66:0x0193  */
    /* JADX WARN: Code duplicated, block: B:67:0x0198  */
    /* JADX WARN: Code duplicated, block: B:70:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:71:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:73:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:74:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:76:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:79:0x01f6  */
    /* JADX WARN: Code duplicated, block: B:81:0x01f9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:82:0x01fb  */
    /* JADX WARN: Code duplicated, block: B:83:0x01fd  */
    /* JADX WARN: Code duplicated, block: B:86:0x0203  */
    /* JADX WARN: Code duplicated, block: B:90:0x0214  */
    /* JADX WARN: Code duplicated, block: B:92:0x0218  */
    /* JADX WARN: Code duplicated, block: B:95:0x021f  */
    /* JADX WARN: Code duplicated, block: B:97:0x0223  */
    /* JADX WARN: Code duplicated, block: B:99:0x022c A[DONT_INVERT] */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        Iterator it;
        ArrayList arrayList;
        int i;
        boolean z;
        int i2;
        nn9 nn9Var;
        List list;
        vn9 vn9VarE0;
        int i3;
        String apiUrl;
        String strA;
        String str;
        int i4;
        xxe xxeVar;
        b40.c cVar;
        xxe xxeVar2;
        b40.a aVar;
        List list2;
        int size;
        q6p q6pVar;
        int i5;
        h70 h70Var;
        String str2;
        int i6;
        String str3;
        String str4;
        cpy cpyVarG0;
        cpy cpyVarG1;
        boolean z2;
        String strC;
        double d;
        lb10 w3lVar;
        String str5;
        uoy uoyVarE;
        long jQ;
        int i7;
        cpy apyVar;
        long jQ2;
        Integer numValueOf;
        int i8;
        String str6;
        String str7;
        List list3 = this.h;
        Map map = this.i;
        Map map2 = this.j;
        List list4 = this.k;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        hzg.W(obj);
        vxe vxeVar = this.l;
        sx5 sx5Var = vxeVar.f;
        Map mapO = sx5.o(list3);
        List list5 = this.m;
        ArrayList arrayList2 = new ArrayList(jz4.q(10, list5));
        Iterator it2 = list5.iterator();
        while (it2.hasNext()) {
            t60 t60Var = (t60) it2.next();
            y60 y60Var = t60Var.f;
            long j = y60Var.b;
            List list6 = (List) mapO.get(new v30(y60Var.b));
            if (list6 != null) {
                ArrayList arrayList3 = new ArrayList();
                Iterator it3 = list6.iterator();
                while (it3.hasNext()) {
                    Object next = it3.next();
                    Iterator it4 = it3;
                    long j2 = ((l220) next).a;
                    Iterator it5 = it2;
                    ArrayList arrayList4 = arrayList2;
                    if (!l220.b(j2, 1001L) && !l220.b(j2, 1003L)) {
                        arrayList3.add(next);
                    }
                    it3 = it4;
                    arrayList2 = arrayList4;
                    it2 = it5;
                }
                it = it2;
                arrayList = arrayList2;
                i = 1;
                z = !arrayList3.isEmpty();
            } else {
                it = it2;
                arrayList = arrayList2;
                i = 1;
                z = false;
            }
            List list7 = list4;
            if (!(list7 instanceof Collection) || !list7.isEmpty()) {
                Iterator it6 = list7.iterator();
                while (true) {
                    if (!it6.hasNext()) {
                        i2 = 0;
                        break;
                    }
                    if (v30.b(((ykw) it6.next()).a, j)) {
                        i2 = i;
                        break;
                    }
                }
            } else {
                i2 = 0;
                break;
            }
            e60 e60Var = this.n;
            l22 l22Var = this.o;
            if (e60Var == null || (nn9Var = e60Var.b.b) == null) {
                nn9Var = l22Var != null ? l22Var.b : null;
            }
            tn9 tn9Var = tn9.a;
            if (i2 != 0) {
                list = list4;
                tfj.i(vxeVar.h, "GetTrailCardViewStateUseCase", d6e.B("Trail ", v30.d(j), " is smart downloaded; marking NotDownloaded"), null, 12);
            } else {
                list = list4;
                if (nn9Var != null) {
                    vn9VarE0 = yg8.e0(nn9Var);
                } else {
                    xxe xxeVar3 = (xxe) map.get(new v30(j));
                    vn9VarE0 = xxeVar3 != null ? (vn9) map2.get(xxeVar3.b) : null;
                    if (vn9VarE0 == null) {
                    }
                }
                nf5 nf5VarC = hw5.c(mapO, j);
                if (vxeVar.a.k() == vok.Metric) {
                    i3 = i;
                } else {
                    i3 = 0;
                }
                nn3.Companion.getClass();
                apiUrl = mn3.a().getApiEnvironment().getApiUrl();
                strA = z7v.a("VSVyEmxVWhNSCAQKbj1aG3k0ZlRQJWEbbzV0EX85XAs=");
                if (e60Var != null) {
                    str = e60Var.a.b;
                } else {
                    if (l22Var != null) {
                        str = l22Var.a.b;
                    } else {
                        str = null;
                    }
                    i4 = i3;
                    pm9 pm9Var = new pm9(un9.a, vn9VarE0);
                    long j3 = y60Var.b;
                    xxeVar = (xxe) map.get(new v30(j3));
                    if (xxeVar != null) {
                        cVar = xxeVar.b;
                    } else {
                        cVar = null;
                    }
                    xxeVar2 = (xxe) map.get(new v30(j));
                    if (xxeVar2 != null) {
                        aVar = xxeVar2.a;
                    } else {
                        aVar = null;
                    }
                    list2 = (List) mapO.get(new v30(j));
                    if (list2 != null) {
                        size = list2.size();
                    } else {
                        size = 0;
                    }
                    if (e60Var != null) {
                        q6pVar = new q6p(e60Var.a.a);
                    } else {
                        q6pVar = null;
                    }
                    if (l22Var != null) {
                        new Long(l22Var.a.a);
                    }
                    apiUrl.getClass();
                    i70 i70Var = t60Var.g;
                    m80 m80Var = t60Var.l;
                    z70 z70Var = t60Var.k;
                    i5 = z70Var.b;
                    h70Var = i70Var.a;
                    str2 = h70Var.b;
                    i6 = o80.a[this.p.ordinal()];
                    vxe vxeVar2 = vxeVar;
                    if (i6 != i) {
                        str3 = null;
                        if (str == null) {
                            if (str2 == null) {
                                str4 = "";
                            } else {
                                str4 = str2;
                            }
                            cpyVarG0 = mbj.g0(str4, "");
                        } else {
                            if (str.length() <= 0) {
                                str = null;
                            }
                            if (str != null) {
                                cpyVarG0 = new apy(str);
                            } else {
                                if (str2 == null) {
                                    str4 = "";
                                } else {
                                    str4 = str2;
                                }
                                cpyVarG0 = mbj.g0(str4, "");
                            }
                        }
                        cpyVarG1 = cpyVarG0;
                    } else {
                        if (i6 == 2) {
                            k530.a();
                            return null;
                        }
                        if (str2 == null) {
                            str6 = "";
                        } else {
                            str6 = str2;
                        }
                        str7 = h70Var.f;
                        if (str7 == null) {
                            str7 = "";
                        }
                        cpyVarG1 = mbj.g0(str6, str7);
                        str3 = null;
                    }
                    if (y60Var.d != 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (Intrinsics.g(i5, 0) > 0) {
                        ydg ydgVar = rdg.a;
                        strC = c0f.C(j, new ydg(250, 250), apiUrl, strA);
                    } else {
                        strC = str3;
                    }
                    oeg oegVar = new oeg(apiUrl, d6e.j(j, "trails/", "/profile_photo"), beg.c, tdg.b, null, false, null, false, false, null, null, null, null, null, null, 65520);
                    i80 i80Var = m80Var.a;
                    l80 l80Var = m80Var.b;
                    uiz uizVar = new uiz(i80Var.e, z70Var.a);
                    sf9 sf9VarN = wv7.N(i80Var.c);
                    DecimalFormat decimalFormat = new DecimalFormat("###,###,##0.00");
                    decimalFormat.setDecimalFormatSymbols(new DecimalFormatSymbols(Locale.getDefault()));
                    Unit unit = Unit.a;
                    d = l80Var.a;
                    if (i4 != 0) {
                        w3lVar = new xih(n3l.i(d));
                    } else {
                        w3lVar = new w3l(n3l.j(d));
                    }
                    str5 = decimalFormat.format(w3lVar.getValue());
                    if (i4 != 0) {
                        uoyVarE = dpy.e(R.string.distance_kilometers_label, yjx.g(str5, str5));
                    } else {
                        uoyVarE = dpy.e(R.string.distance_miles_label, yjx.g(str5, str5));
                    }
                    siz sizVar = new siz(uoyVarE);
                    long j4 = l80Var.c;
                    vu9 vu9Var = wu9.c;
                    jQ = wu9.q(j4, cv9.HOURS);
                    if (jQ > 0) {
                        i7 = 1;
                        apyVar = dpy.e(R.string.content_card_estimate_hours, dpy.f(String.valueOf(jQ)));
                    } else {
                        i7 = 1;
                        apyVar = new apy("");
                    }
                    jQ2 = wu9.q(j4, cv9.MINUTES) % 60;
                    if (jQ2 > 0) {
                        numValueOf = Integer.valueOf((int) jQ2);
                    } else {
                        numValueOf = str3;
                    }
                    tiz tizVar = new tiz(apyVar, numValueOf);
                    if (this.q) {
                        i8 = i7;
                    } else {
                        i8 = i5;
                    }
                    ArrayList arrayList5 = arrayList;
                    arrayList5.add(new yiz(dpy.f(t60Var.c.c), cpyVarG1, z, nf5VarC, pm9Var, z2, strC, uizVar, sf9VarN, sizVar, tizVar, j3, cVar, aVar, false, size, i8, odg.m580constructorimpl(oegVar.p), q6pVar));
                    arrayList2 = arrayList5;
                    it2 = it;
                    list4 = list;
                    map2 = map2;
                    vxeVar = vxeVar2;
                    map = map;
                    mapO = mapO;
                }
                i4 = i3;
                pm9 pm9Var2 = new pm9(un9.a, vn9VarE0);
                long j5 = y60Var.b;
                xxeVar = (xxe) map.get(new v30(j5));
                if (xxeVar != null) {
                    cVar = xxeVar.b;
                } else {
                    cVar = null;
                }
                xxeVar2 = (xxe) map.get(new v30(j));
                if (xxeVar2 != null) {
                    aVar = xxeVar2.a;
                } else {
                    aVar = null;
                }
                list2 = (List) mapO.get(new v30(j));
                if (list2 != null) {
                    size = list2.size();
                } else {
                    size = 0;
                }
                if (e60Var != null) {
                    q6pVar = new q6p(e60Var.a.a);
                } else {
                    q6pVar = null;
                }
                if (l22Var != null) {
                    new Long(l22Var.a.a);
                }
                apiUrl.getClass();
                i70 i70Var2 = t60Var.g;
                m80 m80Var2 = t60Var.l;
                z70 z70Var2 = t60Var.k;
                i5 = z70Var2.b;
                h70Var = i70Var2.a;
                str2 = h70Var.b;
                i6 = o80.a[this.p.ordinal()];
                vxe vxeVar3 = vxeVar;
                if (i6 != i) {
                    str3 = null;
                    if (str == null) {
                        if (str2 == null) {
                            str4 = "";
                        } else {
                            str4 = str2;
                        }
                        cpyVarG0 = mbj.g0(str4, "");
                    } else {
                        if (str.length() <= 0) {
                            str = null;
                        }
                        if (str != null) {
                            cpyVarG0 = new apy(str);
                        } else {
                            if (str2 == null) {
                                str4 = "";
                            } else {
                                str4 = str2;
                            }
                            cpyVarG0 = mbj.g0(str4, "");
                        }
                    }
                    cpyVarG1 = cpyVarG0;
                } else {
                    if (i6 == 2) {
                        k530.a();
                        return null;
                    }
                    if (str2 == null) {
                        str6 = "";
                    } else {
                        str6 = str2;
                    }
                    str7 = h70Var.f;
                    if (str7 == null) {
                        str7 = "";
                    }
                    cpyVarG1 = mbj.g0(str6, str7);
                    str3 = null;
                }
                if (y60Var.d != 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (Intrinsics.g(i5, 0) > 0) {
                    ydg ydgVar2 = rdg.a;
                    strC = c0f.C(j, new ydg(250, 250), apiUrl, strA);
                } else {
                    strC = str3;
                }
                oeg oegVar2 = new oeg(apiUrl, d6e.j(j, "trails/", "/profile_photo"), beg.c, tdg.b, null, false, null, false, false, null, null, null, null, null, null, 65520);
                i80 i80Var2 = m80Var2.a;
                l80 l80Var2 = m80Var2.b;
                uiz uizVar2 = new uiz(i80Var2.e, z70Var2.a);
                sf9 sf9VarN2 = wv7.N(i80Var2.c);
                DecimalFormat decimalFormat2 = new DecimalFormat("###,###,##0.00");
                decimalFormat2.setDecimalFormatSymbols(new DecimalFormatSymbols(Locale.getDefault()));
                Unit unit2 = Unit.a;
                d = l80Var2.a;
                if (i4 != 0) {
                    w3lVar = new xih(n3l.i(d));
                } else {
                    w3lVar = new w3l(n3l.j(d));
                }
                str5 = decimalFormat2.format(w3lVar.getValue());
                if (i4 != 0) {
                    uoyVarE = dpy.e(R.string.distance_kilometers_label, yjx.g(str5, str5));
                } else {
                    uoyVarE = dpy.e(R.string.distance_miles_label, yjx.g(str5, str5));
                }
                siz sizVar2 = new siz(uoyVarE);
                long j6 = l80Var2.c;
                vu9 vu9Var2 = wu9.c;
                jQ = wu9.q(j6, cv9.HOURS);
                if (jQ > 0) {
                    i7 = 1;
                    apyVar = dpy.e(R.string.content_card_estimate_hours, dpy.f(String.valueOf(jQ)));
                } else {
                    i7 = 1;
                    apyVar = new apy("");
                }
                jQ2 = wu9.q(j6, cv9.MINUTES) % 60;
                if (jQ2 > 0) {
                    numValueOf = Integer.valueOf((int) jQ2);
                } else {
                    numValueOf = str3;
                }
                tiz tizVar2 = new tiz(apyVar, numValueOf);
                if (this.q) {
                    i8 = i7;
                } else {
                    i8 = i5;
                }
                ArrayList arrayList6 = arrayList;
                arrayList6.add(new yiz(dpy.f(t60Var.c.c), cpyVarG1, z, nf5VarC, pm9Var2, z2, strC, uizVar2, sf9VarN2, sizVar2, tizVar2, j5, cVar, aVar, false, size, i8, odg.m580constructorimpl(oegVar2.p), q6pVar));
                arrayList2 = arrayList6;
                it2 = it;
                list4 = list;
                map2 = map2;
                vxeVar = vxeVar3;
                map = map;
                mapO = mapO;
            }
            vn9VarE0 = tn9Var;
            nf5 nf5VarC2 = hw5.c(mapO, j);
            if (vxeVar.a.k() == vok.Metric) {
                i3 = i;
            } else {
                i3 = 0;
            }
            nn3.Companion.getClass();
            apiUrl = mn3.a().getApiEnvironment().getApiUrl();
            strA = z7v.a("VSVyEmxVWhNSCAQKbj1aG3k0ZlRQJWEbbzV0EX85XAs=");
            if (e60Var != null) {
                str = e60Var.a.b;
            } else {
                if (l22Var != null) {
                    str = l22Var.a.b;
                } else {
                    str = null;
                }
                i4 = i3;
                pm9 pm9Var3 = new pm9(un9.a, vn9VarE0);
                long j7 = y60Var.b;
                xxeVar = (xxe) map.get(new v30(j7));
                if (xxeVar != null) {
                    cVar = xxeVar.b;
                } else {
                    cVar = null;
                }
                xxeVar2 = (xxe) map.get(new v30(j));
                if (xxeVar2 != null) {
                    aVar = xxeVar2.a;
                } else {
                    aVar = null;
                }
                list2 = (List) mapO.get(new v30(j));
                if (list2 != null) {
                    size = list2.size();
                } else {
                    size = 0;
                }
                if (e60Var != null) {
                    q6pVar = new q6p(e60Var.a.a);
                } else {
                    q6pVar = null;
                }
                if (l22Var != null) {
                    new Long(l22Var.a.a);
                }
                apiUrl.getClass();
                i70 i70Var3 = t60Var.g;
                m80 m80Var3 = t60Var.l;
                z70 z70Var3 = t60Var.k;
                i5 = z70Var3.b;
                h70Var = i70Var3.a;
                str2 = h70Var.b;
                i6 = o80.a[this.p.ordinal()];
                vxe vxeVar4 = vxeVar;
                if (i6 != i) {
                    str3 = null;
                    if (str == null) {
                        if (str2 == null) {
                            str4 = "";
                        } else {
                            str4 = str2;
                        }
                        cpyVarG0 = mbj.g0(str4, "");
                    } else {
                        if (str.length() <= 0) {
                            str = null;
                        }
                        if (str != null) {
                            cpyVarG0 = new apy(str);
                        } else {
                            if (str2 == null) {
                                str4 = "";
                            } else {
                                str4 = str2;
                            }
                            cpyVarG0 = mbj.g0(str4, "");
                        }
                    }
                    cpyVarG1 = cpyVarG0;
                } else {
                    if (i6 == 2) {
                        k530.a();
                        return null;
                    }
                    if (str2 == null) {
                        str6 = "";
                    } else {
                        str6 = str2;
                    }
                    str7 = h70Var.f;
                    if (str7 == null) {
                        str7 = "";
                    }
                    cpyVarG1 = mbj.g0(str6, str7);
                    str3 = null;
                }
                if (y60Var.d != 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (Intrinsics.g(i5, 0) > 0) {
                    ydg ydgVar3 = rdg.a;
                    strC = c0f.C(j, new ydg(250, 250), apiUrl, strA);
                } else {
                    strC = str3;
                }
                oeg oegVar3 = new oeg(apiUrl, d6e.j(j, "trails/", "/profile_photo"), beg.c, tdg.b, null, false, null, false, false, null, null, null, null, null, null, 65520);
                i80 i80Var3 = m80Var3.a;
                l80 l80Var3 = m80Var3.b;
                uiz uizVar3 = new uiz(i80Var3.e, z70Var3.a);
                sf9 sf9VarN3 = wv7.N(i80Var3.c);
                DecimalFormat decimalFormat3 = new DecimalFormat("###,###,##0.00");
                decimalFormat3.setDecimalFormatSymbols(new DecimalFormatSymbols(Locale.getDefault()));
                Unit unit3 = Unit.a;
                d = l80Var3.a;
                if (i4 != 0) {
                    w3lVar = new xih(n3l.i(d));
                } else {
                    w3lVar = new w3l(n3l.j(d));
                }
                str5 = decimalFormat3.format(w3lVar.getValue());
                if (i4 != 0) {
                    uoyVarE = dpy.e(R.string.distance_kilometers_label, yjx.g(str5, str5));
                } else {
                    uoyVarE = dpy.e(R.string.distance_miles_label, yjx.g(str5, str5));
                }
                siz sizVar3 = new siz(uoyVarE);
                long j8 = l80Var3.c;
                vu9 vu9Var3 = wu9.c;
                jQ = wu9.q(j8, cv9.HOURS);
                if (jQ > 0) {
                    i7 = 1;
                    apyVar = dpy.e(R.string.content_card_estimate_hours, dpy.f(String.valueOf(jQ)));
                } else {
                    i7 = 1;
                    apyVar = new apy("");
                }
                jQ2 = wu9.q(j8, cv9.MINUTES) % 60;
                if (jQ2 > 0) {
                    numValueOf = Integer.valueOf((int) jQ2);
                } else {
                    numValueOf = str3;
                }
                tiz tizVar3 = new tiz(apyVar, numValueOf);
                if (this.q) {
                    i8 = i7;
                } else {
                    i8 = i5;
                }
                ArrayList arrayList7 = arrayList;
                arrayList7.add(new yiz(dpy.f(t60Var.c.c), cpyVarG1, z, nf5VarC2, pm9Var3, z2, strC, uizVar3, sf9VarN3, sizVar3, tizVar3, j7, cVar, aVar, false, size, i8, odg.m580constructorimpl(oegVar3.p), q6pVar));
                arrayList2 = arrayList7;
                it2 = it;
                list4 = list;
                map2 = map2;
                vxeVar = vxeVar4;
                map = map;
                mapO = mapO;
            }
            i4 = i3;
            pm9 pm9Var4 = new pm9(un9.a, vn9VarE0);
            long j9 = y60Var.b;
            xxeVar = (xxe) map.get(new v30(j9));
            if (xxeVar != null) {
                cVar = xxeVar.b;
            } else {
                cVar = null;
            }
            xxeVar2 = (xxe) map.get(new v30(j));
            if (xxeVar2 != null) {
                aVar = xxeVar2.a;
            } else {
                aVar = null;
            }
            list2 = (List) mapO.get(new v30(j));
            if (list2 != null) {
                size = list2.size();
            } else {
                size = 0;
            }
            if (e60Var != null) {
                q6pVar = new q6p(e60Var.a.a);
            } else {
                q6pVar = null;
            }
            if (l22Var != null) {
                new Long(l22Var.a.a);
            }
            apiUrl.getClass();
            i70 i70Var4 = t60Var.g;
            m80 m80Var4 = t60Var.l;
            z70 z70Var4 = t60Var.k;
            i5 = z70Var4.b;
            h70Var = i70Var4.a;
            str2 = h70Var.b;
            i6 = o80.a[this.p.ordinal()];
            vxe vxeVar5 = vxeVar;
            if (i6 != i) {
                str3 = null;
                if (str == null) {
                    if (str2 == null) {
                        str4 = "";
                    } else {
                        str4 = str2;
                    }
                    cpyVarG0 = mbj.g0(str4, "");
                } else {
                    if (str.length() <= 0) {
                        str = null;
                    }
                    if (str != null) {
                        cpyVarG0 = new apy(str);
                    } else {
                        if (str2 == null) {
                            str4 = "";
                        } else {
                            str4 = str2;
                        }
                        cpyVarG0 = mbj.g0(str4, "");
                    }
                }
                cpyVarG1 = cpyVarG0;
            } else {
                if (i6 == 2) {
                    k530.a();
                    return null;
                }
                if (str2 == null) {
                    str6 = "";
                } else {
                    str6 = str2;
                }
                str7 = h70Var.f;
                if (str7 == null) {
                    str7 = "";
                }
                cpyVarG1 = mbj.g0(str6, str7);
                str3 = null;
            }
            if (y60Var.d != 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (Intrinsics.g(i5, 0) > 0) {
                ydg ydgVar4 = rdg.a;
                strC = c0f.C(j, new ydg(250, 250), apiUrl, strA);
            } else {
                strC = str3;
            }
            oeg oegVar4 = new oeg(apiUrl, d6e.j(j, "trails/", "/profile_photo"), beg.c, tdg.b, null, false, null, false, false, null, null, null, null, null, null, 65520);
            i80 i80Var4 = m80Var4.a;
            l80 l80Var4 = m80Var4.b;
            uiz uizVar4 = new uiz(i80Var4.e, z70Var4.a);
            sf9 sf9VarN4 = wv7.N(i80Var4.c);
            DecimalFormat decimalFormat4 = new DecimalFormat("###,###,##0.00");
            decimalFormat4.setDecimalFormatSymbols(new DecimalFormatSymbols(Locale.getDefault()));
            Unit unit4 = Unit.a;
            d = l80Var4.a;
            if (i4 != 0) {
                w3lVar = new xih(n3l.i(d));
            } else {
                w3lVar = new w3l(n3l.j(d));
            }
            str5 = decimalFormat4.format(w3lVar.getValue());
            if (i4 != 0) {
                uoyVarE = dpy.e(R.string.distance_kilometers_label, yjx.g(str5, str5));
            } else {
                uoyVarE = dpy.e(R.string.distance_miles_label, yjx.g(str5, str5));
            }
            siz sizVar4 = new siz(uoyVarE);
            long j10 = l80Var4.c;
            vu9 vu9Var4 = wu9.c;
            jQ = wu9.q(j10, cv9.HOURS);
            if (jQ > 0) {
                i7 = 1;
                apyVar = dpy.e(R.string.content_card_estimate_hours, dpy.f(String.valueOf(jQ)));
            } else {
                i7 = 1;
                apyVar = new apy("");
            }
            jQ2 = wu9.q(j10, cv9.MINUTES) % 60;
            if (jQ2 > 0) {
                numValueOf = Integer.valueOf((int) jQ2);
            } else {
                numValueOf = str3;
            }
            tiz tizVar4 = new tiz(apyVar, numValueOf);
            if (this.q) {
                i8 = i7;
            } else {
                i8 = i5;
            }
            ArrayList arrayList8 = arrayList;
            arrayList8.add(new yiz(dpy.f(t60Var.c.c), cpyVarG1, z, nf5VarC2, pm9Var4, z2, strC, uizVar4, sf9VarN4, sizVar4, tizVar4, j9, cVar, aVar, false, size, i8, odg.m580constructorimpl(oegVar4.p), q6pVar));
            arrayList2 = arrayList8;
            it2 = it;
            list4 = list;
            map2 = map2;
            vxeVar = vxeVar5;
            map = map;
            mapO = mapO;
        }
        return arrayList2;
    }
}
