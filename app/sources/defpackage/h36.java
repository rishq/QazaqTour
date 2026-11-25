package defpackage;

import android.text.TextUtils;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class h36 extends onj {
    public final /* synthetic */ byte g = 0;
    public final /* synthetic */ Object h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h36(mm60 mm60Var) {
        super(20);
        this.h = mm60Var;
    }

    @Override // defpackage.onj
    public final Object a(Object obj) {
        oy50 oy50Var;
        LinkedHashMap linkedHashMap;
        switch (this.g) {
            case 0:
                String str = (String) obj;
                str.getClass();
                return ((i36) this.h).b.i1(str);
            default:
                String str2 = (String) obj;
                cn1.u(str2);
                mm60 mm60Var = (mm60) this.h;
                mm60Var.Y1();
                cn1.u(str2);
                if (TextUtils.isEmpty(str2) || (oy50Var = (oy50) mm60Var.j.get(str2)) == null || oy50Var.m() == 0) {
                    return null;
                }
                if (!mm60Var.j.containsKey(str2) || mm60Var.j.get(str2) == null) {
                    mm60Var.r2(str2);
                } else {
                    mm60Var.h2(str2, (oy50) mm60Var.j.get(str2));
                }
                h36 h36Var = mm60Var.l;
                synchronized (h36Var.c) {
                    Set setEntrySet = h36Var.b.a.entrySet();
                    setEntrySet.getClass();
                    linkedHashMap = new LinkedHashMap(setEntrySet.size());
                    Set<Map.Entry> setEntrySet2 = h36Var.b.a.entrySet();
                    setEntrySet2.getClass();
                    for (Map.Entry entry : setEntrySet2) {
                        linkedHashMap.put(entry.getKey(), entry.getValue());
                    }
                }
                return (l740) linkedHashMap.get(str2);
        }
    }

    @Override // defpackage.onj
    public void b(Object obj, Object obj2, Object obj3) throws Exception {
        switch (this.g) {
            case 0:
                ufu ufuVar = (ufu) obj2;
                ((String) obj).getClass();
                ufuVar.getClass();
                ufuVar.close();
                break;
            default:
                super.b(obj, obj2, obj3);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h36(i36 i36Var) {
        super(25);
        this.h = i36Var;
    }
}
