package defpackage;

import android.view.View;
import android.view.ViewGroup;
import androidx.compose.runtime.b;
import io.ktor.utils.io.ByteChannelKt;
import io.netty.channel.AdaptiveRecvByteBufAllocator;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class ghz {
    /* JADX WARN: Code duplicated, block: B:100:0x024d  */
    /* JADX WARN: Code duplicated, block: B:64:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:67:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:68:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:72:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:75:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:76:0x01e3  */
    /* JADX WARN: Code duplicated, block: B:82:0x01fd  */
    /* JADX WARN: Code duplicated, block: B:85:0x0216  */
    /* JADX WARN: Code duplicated, block: B:86:0x0219  */
    /* JADX WARN: Code duplicated, block: B:92:0x022c  */
    /* JADX WARN: Code duplicated, block: B:96:0x023d  */
    public static final void a(jhz jhzVar, pm9 pm9Var, boolean z, ygz ygzVar, z930 z930Var, n0g n0gVar, Function0 function0, o7l o7lVar, rk5 rk5Var, int i) {
        z930 z930Var2;
        wce wceVar;
        pk5 pk5Var;
        Object objO0;
        boolean z2;
        boolean zJ;
        Object objO1;
        boolean z3;
        boolean zJ2;
        Object nbfVar;
        int i2;
        byte b;
        boolean z4;
        boolean zJ3;
        Object objO2;
        boolean zJ4;
        Object objO3;
        pm9Var.getClass();
        ygzVar.getClass();
        function0.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(481500633);
        int i3 = i | (wceVar2.j(jhzVar) ? 4 : 2) | (wceVar2.h(pm9Var) ? 32 : 16) | (wceVar2.i(z) ? 256 : 128) | (wceVar2.h(ygzVar) ? 2048 : 1024) | (wceVar2.h(z930Var) ? 16384 : 8192) | (wceVar2.h(n0gVar) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM) | (wceVar2.j(function0) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288) | (wceVar2.h(o7lVar) ? 8388608 : 4194304);
        if (wceVar2.t0(i3 & 1, (4793491 & i3) != 4793490)) {
            kif kifVar = (kif) wceVar2.n(lm5.l);
            int i4 = jhzVar.a;
            y60 y60Var = jhzVar.b;
            Object objO4 = wceVar2.o0();
            pk5 pk5Var2 = qk5.a;
            if (objO4 == pk5Var2) {
                objO4 = b.d(Boolean.FALSE, vlf.t);
                wceVar2.R0(objO4);
            }
            uhl uhlVar = (uhl) objO4;
            int i5 = i3 & 7168;
            boolean zJ5 = (i5 == 2048) | wceVar2.j(y60Var) | wceVar2.f(i4);
            Object objO5 = wceVar2.o0();
            byte b2 = 6;
            if (zJ5 || objO5 == pk5Var2) {
                objO5 = new ura(ygzVar, y60Var, i4, b2);
                wceVar2.R0(objO5);
            }
            Function0 function1 = (Function0) objO5;
            String string = jhzVar.f.toString();
            string.getClass();
            String string2 = jhzVar.g.toString();
            string2.getClass();
            apy apyVarF = dpy.f(jhzVar.d);
            apy apyVarF2 = dpy.f(jhzVar.e);
            apy apyVar = new apy(string);
            apy apyVar2 = new apy(string2);
            boolean z5 = jhzVar.h;
            boolean z6 = jhzVar.i;
            nf5 nf5Var = jhzVar.j;
            boolean z7 = jhzVar.k;
            boolean zBooleanValue = ((Boolean) uhlVar.getValue()).booleanValue();
            String str = jhzVar.m;
            long jB = y60Var.b();
            ziz zizVar = new ziz(apyVarF, apyVarF2, apyVar, dpy.f(String.valueOf(jhzVar.q)), apyVar2, wv7.N(jhzVar.p), z5, z6, nf5Var, pm9Var, z7, zBooleanValue, str, z, jhzVar.o, jhzVar.n, jB);
            boolean z8 = (i3 & 458752) == 131072;
            Object objO6 = wceVar2.o0();
            if (z8) {
                pk5Var = pk5Var2;
            } else {
                pk5Var = pk5Var2;
                if (objO6 == pk5Var) {
                }
                Function1 function2 = (Function1) objO6;
                objO0 = wceVar2.o0();
                if (objO0 == pk5Var) {
                    objO0 = new kmt(uhlVar, (byte) 26);
                    wceVar2.R0(objO0);
                }
                Function0 function3 = (Function0) objO0;
                if (i5 != 2048) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                zJ = z2 | wceVar2.j(jhzVar) | wceVar2.j(y60Var);
                objO1 = wceVar2.o0();
                if (zJ || objO1 == pk5Var) {
                    objO1 = new wrr(ygzVar, jhzVar, y60Var, (byte) 22);
                    wceVar2.R0(objO1);
                }
                Function0 function4 = (Function0) objO1;
                boolean zJ6 = wceVar2.j(kifVar);
                if (i5 != 2048) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                zJ2 = zJ6 | z3 | wceVar2.j(y60Var) | wceVar2.f(i4);
                Object objO7 = wceVar2.o0();
                if (!zJ2 || objO7 == pk5Var) {
                    i2 = i5;
                    b = 6;
                    nbfVar = new nbf((Object) kifVar, (Object) ygzVar, (Object) y60Var, i4, (byte) 4);
                    wceVar2.R0(nbfVar);
                } else {
                    i2 = i5;
                    nbfVar = objO7;
                    b = 6;
                }
                Function0 function5 = (Function0) nbfVar;
                if ((i3 & 57344) != 16384) {
                    z4 = false;
                } else {
                    z4 = true;
                }
                zJ3 = z4 | wceVar2.j(y60Var);
                objO2 = wceVar2.o0();
                if (!zJ3 || objO2 == pk5Var) {
                    z930Var2 = z930Var;
                    objO2 = new hny(z930Var2, y60Var, b);
                    wceVar2.R0(objO2);
                } else {
                    z930Var2 = z930Var;
                }
                Function0 function6 = (Function0) objO2;
                zJ4 = (i2 == 2048) | wceVar2.j(y60Var);
                objO3 = wceVar2.o0();
                if (zJ4 || objO3 == pk5Var) {
                    objO3 = new hny((Object) ygzVar, (Object) y60Var, (byte) 7);
                    wceVar2.R0(objO3);
                }
                wceVar = wceVar2;
                shz.f(zizVar, function1, function2, function3, function4, function5, function6, function0, (Function0) objO3, o7lVar, wceVar, ((i3 << 3) & 29360128) | 3072 | (1879048192 & (i3 << 6)));
            }
            objO6 = new lqw((Object) n0gVar, (byte) 20);
            wceVar2.R0(objO6);
            Function1 function7 = (Function1) objO6;
            objO0 = wceVar2.o0();
            if (objO0 == pk5Var) {
                objO0 = new kmt(uhlVar, (byte) 26);
                wceVar2.R0(objO0);
            }
            Function0 function8 = (Function0) objO0;
            if (i5 != 2048) {
                z2 = false;
            } else {
                z2 = true;
            }
            zJ = z2 | wceVar2.j(jhzVar) | wceVar2.j(y60Var);
            objO1 = wceVar2.o0();
            if (zJ) {
                objO1 = new wrr(ygzVar, jhzVar, y60Var, (byte) 22);
                wceVar2.R0(objO1);
            } else {
                objO1 = new wrr(ygzVar, jhzVar, y60Var, (byte) 22);
                wceVar2.R0(objO1);
            }
            Function0 function9 = (Function0) objO1;
            boolean zJ7 = wceVar2.j(kifVar);
            if (i5 != 2048) {
                z3 = false;
            } else {
                z3 = true;
            }
            zJ2 = zJ7 | z3 | wceVar2.j(y60Var) | wceVar2.f(i4);
            Object objO8 = wceVar2.o0();
            if (zJ2) {
                i2 = i5;
                b = 6;
                nbfVar = new nbf((Object) kifVar, (Object) ygzVar, (Object) y60Var, i4, (byte) 4);
                wceVar2.R0(nbfVar);
            } else {
                i2 = i5;
                b = 6;
                nbfVar = new nbf((Object) kifVar, (Object) ygzVar, (Object) y60Var, i4, (byte) 4);
                wceVar2.R0(nbfVar);
            }
            Function0 function10 = (Function0) nbfVar;
            if ((i3 & 57344) != 16384) {
                z4 = false;
            } else {
                z4 = true;
            }
            zJ3 = z4 | wceVar2.j(y60Var);
            objO2 = wceVar2.o0();
            if (zJ3) {
                z930Var2 = z930Var;
                objO2 = new hny(z930Var2, y60Var, b);
                wceVar2.R0(objO2);
            } else {
                z930Var2 = z930Var;
                objO2 = new hny(z930Var2, y60Var, b);
                wceVar2.R0(objO2);
            }
            Function0 function11 = (Function0) objO2;
            zJ4 = (i2 == 2048) | wceVar2.j(y60Var);
            objO3 = wceVar2.o0();
            if (zJ4) {
                objO3 = new hny((Object) ygzVar, (Object) y60Var, (byte) 7);
                wceVar2.R0(objO3);
            } else {
                objO3 = new hny((Object) ygzVar, (Object) y60Var, (byte) 7);
                wceVar2.R0(objO3);
            }
            wceVar = wceVar2;
            shz.f(zizVar, function1, function7, function8, function9, function10, function11, function0, (Function0) objO3, o7lVar, wceVar, ((i3 << 3) & 29360128) | 3072 | (1879048192 & (i3 << 6)));
        } else {
            z930Var2 = z930Var;
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new n14(jhzVar, pm9Var, z, ygzVar, z930Var2, n0gVar, function0, o7lVar, i);
        }
    }

    public static final rz4 b(View view, Function1 function1) {
        ArrayList arrayList = new ArrayList();
        if (((Boolean) function1.invoke(view)).booleanValue()) {
            arrayList.add(view);
        }
        if (view instanceof ViewGroup) {
            oz4.v(arrayList, zlv.k(d8j.I((ViewGroup) view), new chy(function1, (byte) 20)));
        }
        return new rz4(arrayList, (byte) 0);
    }

    public static final r830 c(t930 t930Var) {
        t930Var.getClass();
        return new r830(t930Var.a, t930Var.t);
    }

    public static final v5b d(v5b v5bVar, v5b v5bVar2) {
        Map mapH = v5bVar.p;
        Map map = v5bVar2 != null ? v5bVar2.p : null;
        if (mapH == null) {
            mapH = map;
        } else if (map != null) {
            mapH = sjk.h(map, mapH);
        }
        Map map2 = mapH;
        Map mapH2 = v5bVar.q;
        Map map3 = v5bVar2 != null ? v5bVar2.q : null;
        if (mapH2 == null) {
            mapH2 = map3;
        } else if (map3 != null) {
            mapH2 = sjk.h(map3, mapH2);
        }
        Map map4 = mapH2;
        Map mapE = e(v5bVar.r, v5bVar2 != null ? v5bVar2.r : null, wa1.J);
        u5b u5bVarA = v5bVar.a();
        String str = v5bVar.a;
        String str2 = v5bVar2 != null ? v5bVar2.a : null;
        if (str == null) {
            str = str2;
        }
        u5bVarA.a = str;
        String str3 = v5bVar.b;
        String str4 = v5bVar2 != null ? v5bVar2.b : null;
        if (str3 == null) {
            str3 = str4;
        }
        u5bVarA.b = str3;
        String str5 = v5bVar.c;
        String str6 = v5bVar2 != null ? v5bVar2.c : null;
        if (str5 == null) {
            str5 = str6;
        }
        u5bVarA.c = str5;
        String str7 = v5bVar.d;
        String str8 = v5bVar2 != null ? v5bVar2.d : null;
        if (str7 == null) {
            str7 = str8;
        }
        u5bVarA.d = str7;
        String str9 = v5bVar.e;
        String str10 = v5bVar2 != null ? v5bVar2.e : null;
        if (str9 == null) {
            str9 = str10;
        }
        u5bVarA.e = str9;
        String str11 = v5bVar.f;
        String str12 = v5bVar2 != null ? v5bVar2.f : null;
        if (str11 == null) {
            str11 = str12;
        }
        u5bVarA.f = str11;
        String str13 = v5bVar.g;
        String str14 = v5bVar2 != null ? v5bVar2.g : null;
        if (str13 == null) {
            str13 = str14;
        }
        u5bVarA.g = str13;
        String str15 = v5bVar.h;
        String str16 = v5bVar2 != null ? v5bVar2.h : null;
        if (str15 == null) {
            str15 = str16;
        }
        u5bVarA.h = str15;
        String str17 = v5bVar.i;
        String str18 = v5bVar2 != null ? v5bVar2.i : null;
        if (str17 == null) {
            str17 = str18;
        }
        u5bVarA.i = str17;
        String str19 = v5bVar.j;
        String str20 = v5bVar2 != null ? v5bVar2.j : null;
        if (str19 == null) {
            str19 = str20;
        }
        u5bVarA.j = str19;
        String str21 = v5bVar.k;
        String str22 = v5bVar2 != null ? v5bVar2.k : null;
        if (str21 == null) {
            str21 = str22;
        }
        u5bVarA.k = str21;
        String str23 = v5bVar.l;
        String str24 = v5bVar2 != null ? v5bVar2.l : null;
        if (str23 == null) {
            str23 = str24;
        }
        u5bVarA.l = str23;
        String str25 = v5bVar.m;
        String str26 = v5bVar2 != null ? v5bVar2.m : null;
        if (str25 == null) {
            str25 = str26;
        }
        u5bVarA.m = str25;
        String str27 = v5bVar.n;
        String str28 = v5bVar2 != null ? v5bVar2.n : null;
        if (str27 == null) {
            str27 = str28;
        }
        u5bVarA.n = str27;
        String str29 = v5bVar.o;
        String str30 = v5bVar2 != null ? v5bVar2.o : null;
        if (str29 == null) {
            str29 = str30;
        }
        u5bVarA.o = str29;
        u5bVarA.p = map2 != null ? new LinkedHashMap(map2) : null;
        u5bVarA.q = map4 != null ? new LinkedHashMap(map4) : null;
        u5bVarA.b(mapE);
        return u5bVarA.a();
    }

    public static final Map e(Map map, Map map2, Function2 function2) {
        if (map == null) {
            return map2;
        }
        if (map2 == null) {
            return map;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            Object value = entry.getValue();
            Object obj = map2.get(str);
            if (obj != null) {
                value = function2.invoke(value, obj);
            }
            if (value != null) {
                linkedHashMap.put(str, value);
            }
        }
        for (Map.Entry entry2 : map2.entrySet()) {
            String str2 = (String) entry2.getKey();
            Object value2 = entry2.getValue();
            if (!linkedHashMap.containsKey(str2)) {
                linkedHashMap.put(str2, value2);
            }
        }
        return linkedHashMap;
    }
}
