package defpackage;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class hls extends fz4 {
    public final ceh b;
    public final t42 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hls(ceh cehVar, egh eghVar) {
        super(eghVar);
        cehVar.getClass();
        eghVar.getClass();
        this.b = cehVar;
        emv descriptor = eghVar.getDescriptor();
        descriptor.getClass();
        this.c = new t42(descriptor, (byte) 0);
    }

    @Override // defpackage.y1
    public final Object a(int i) {
        return i == -1 ? new ArrayList() : new ArrayList(i);
    }

    @Override // defpackage.y1
    public final int b(Object obj) {
        ArrayList arrayList = (ArrayList) obj;
        arrayList.getClass();
        return arrayList.size();
    }

    @Override // defpackage.y1
    public final Iterator c(Object obj) {
        Object[] objArr = (Object[]) obj;
        objArr.getClass();
        return new s3(objArr);
    }

    @Override // defpackage.y1
    public final int d(Object obj) {
        Object[] objArr = (Object[]) obj;
        objArr.getClass();
        return objArr.length;
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return this.c;
    }

    @Override // defpackage.y1
    public final Object h(Object obj) {
        ArrayList arrayList = (ArrayList) obj;
        arrayList.getClass();
        ceh cehVar = this.b;
        cehVar.getClass();
        Object objNewInstance = Array.newInstance((Class<?>) vbh.E(cehVar), arrayList.size());
        objNewInstance.getClass();
        Object[] array = arrayList.toArray((Object[]) objNewInstance);
        array.getClass();
        return array;
    }

    @Override // defpackage.fz4
    public final void i(int i, Object obj, Object obj2) {
        ArrayList arrayList = (ArrayList) obj;
        arrayList.getClass();
        arrayList.add(i, obj2);
    }
}
