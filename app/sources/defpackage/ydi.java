package defpackage;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ydi extends p4k {
    public final xdi c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ydi(egh eghVar, egh eghVar2) {
        super(eghVar, eghVar2);
        eghVar.getClass();
        eghVar2.getClass();
        emv descriptor = eghVar.getDescriptor();
        emv descriptor2 = eghVar2.getDescriptor();
        descriptor.getClass();
        descriptor2.getClass();
        this.c = new xdi("kotlin.collections.LinkedHashMap", descriptor, descriptor2);
    }

    @Override // defpackage.y1
    public final Object a(int i) {
        return i == -1 ? new LinkedHashMap() : sm30.l(i);
    }

    @Override // defpackage.y1
    public final int b(Object obj) {
        LinkedHashMap linkedHashMap = (LinkedHashMap) obj;
        linkedHashMap.getClass();
        return linkedHashMap.size() * 2;
    }

    @Override // defpackage.y1
    public final Iterator c(Object obj) {
        Map map = (Map) obj;
        map.getClass();
        return map.entrySet().iterator();
    }

    @Override // defpackage.y1
    public final int d(Object obj) {
        Map map = (Map) obj;
        map.getClass();
        return map.size();
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return this.c;
    }

    @Override // defpackage.y1
    public final Object h(Object obj) {
        LinkedHashMap linkedHashMap = (LinkedHashMap) obj;
        linkedHashMap.getClass();
        return linkedHashMap;
    }
}
