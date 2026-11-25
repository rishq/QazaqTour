package defpackage;

import android.os.SystemClock;
import com.qazaqtour.qazaqtour.ui.navigator.NavigatorComposeFragment;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class psd implements m8i {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ psd(r8i r8iVar, Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // defpackage.m8i
    public final void a() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                zt9 zt9Var = ((ztd) obj).g;
                urd urdVar = (urd) zt9Var.d;
                zdk zdkVar = (zdk) zt9Var.c;
                LinkedHashMap linkedHashMap = (LinkedHashMap) zdkVar.e;
                ((duy) ((g4y) zdkVar.b)).getClass();
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                LinkedHashMap linkedHashMap2 = (LinkedHashMap) zdkVar.d;
                for (Map.Entry entry : linkedHashMap2.entrySet()) {
                    a9v a9vVar = (a9v) entry.getKey();
                    String str = a9vVar.a;
                    linkedHashMap.put(a9vVar, Long.valueOf((jElapsedRealtime - ((Number) entry.getValue()).longValue()) + ((Number) linkedHashMap.getOrDefault(a9vVar, 0L)).longValue()));
                }
                LinkedHashMap linkedHashMap3 = new LinkedHashMap(rjk.a(linkedHashMap.size()));
                for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                    Object key = entry2.getKey();
                    long jLongValue = ((Number) entry2.getValue()).longValue();
                    vu9 vu9Var = wu9.c;
                    linkedHashMap3.put(key, Long.valueOf(jLongValue / wu9.f(bb20.G0(1, cv9.SECONDS))));
                }
                zdkVar.c = jaa.b;
                linkedHashMap2.clear();
                linkedHashMap.clear();
                for (Map.Entry entry3 : linkedHashMap3.entrySet()) {
                    a9v a9vVar2 = (a9v) entry3.getKey();
                    String str2 = a9vVar2.a;
                    long jLongValue2 = ((Number) entry3.getValue()).longValue();
                    u8v u8vVar = (u8v) ((Map) zt9Var.f).get(a9vVar2);
                    if (u8vVar != null) {
                        hz0 hz0Var = urdVar.b;
                        String strA = u8vVar.a();
                        Long lC = u8vVar.c();
                        String strD = u8vVar.d();
                        List listB = u8vVar.b();
                        r8v r8vVar = u8vVar instanceof r8v ? (r8v) u8vVar : null;
                        Long l = r8vVar != null ? r8vVar.e : null;
                        s8v s8vVar = u8vVar instanceof s8v ? (s8v) u8vVar : null;
                        hz0Var.b(new fsd(strD, Long.valueOf(jLongValue2), l, s8vVar != null ? s8vVar.e : null, listB, lC, strA));
                    }
                }
                Long l2 = (Long) zt9Var.g;
                if (l2 != null) {
                    long jLongValue3 = l2.longValue();
                    ((duy) ((g4y) zt9Var.e)).getClass();
                    long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jLongValue3;
                    vu9 vu9Var2 = wu9.c;
                    urdVar.b.b(new gsd(Long.valueOf(jElapsedRealtime2 / wu9.f(bb20.G0(1, cv9.SECONDS)))));
                }
                aaa aaaVar = aaa.b;
                aaaVar.getClass();
                zt9Var.f = aaaVar;
                zt9Var.g = null;
                break;
            case 1:
                s7f s7fVarN0 = ((NavigatorComposeFragment) obj).n0();
                y1x y1xVar = s7fVarN0.n;
                if (y1xVar != null) {
                    y1xVar.a(null);
                }
                s7fVarN0.n = null;
                break;
            case 2:
                osu osuVar = (osu) obj;
                y1x y1xVar2 = osuVar.w;
                if (y1xVar2 != null) {
                    y1xVar2.a(null);
                }
                osuVar.w = null;
                y1x y1xVar3 = osuVar.x;
                if (y1xVar3 != null) {
                    y1xVar3.a(null);
                }
                break;
            default:
                ((m2b) ((q3j) obj).a).M(false);
                break;
        }
    }
}
