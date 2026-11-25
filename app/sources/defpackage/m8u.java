package defpackage;

import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class m8u implements egh {
    public static final m8u a = new m8u();
    public static final LinkedHashMap b;
    public static final i5r c;

    static {
        wra entries = l8u.getEntries();
        int iA = rjk.a(jz4.q(10, entries));
        if (iA < 16) {
            iA = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iA);
        for (Object obj : entries) {
            linkedHashMap.put(((l8u) obj).getRawName(), obj);
        }
        b = linkedHashMap;
        c = ut3.P("IconCode", e5r.C);
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        l8u l8uVar = (l8u) b.get(xh8Var.B());
        return l8uVar == null ? l8u.Unknown : l8uVar;
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return c;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        l8u l8uVar = (l8u) obj;
        l8uVar.getClass();
        taaVar.G(l8uVar.getRawName());
    }
}
