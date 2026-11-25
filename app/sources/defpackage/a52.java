package defpackage;

import java.util.ArrayList;
import java.util.LinkedHashSet;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class a52 extends hz4 {
    public final /* synthetic */ byte b;
    public final rji c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a52(egh eghVar, byte b) {
        super(eghVar);
        this.b = b;
        eghVar.getClass();
        switch (b) {
            case 1:
                super(eghVar);
                emv descriptor = eghVar.getDescriptor();
                descriptor.getClass();
                this.c = new z42(descriptor, (byte) 1);
                break;
            default:
                emv descriptor2 = eghVar.getDescriptor();
                descriptor2.getClass();
                this.c = new z42(descriptor2, (byte) 0);
                break;
        }
    }

    @Override // defpackage.y1
    public final Object a(int i) {
        switch (this.b) {
            case 0:
                return i == -1 ? new ArrayList() : new ArrayList(i);
            default:
                return i == -1 ? new LinkedHashSet() : sm30.m(i);
        }
    }

    @Override // defpackage.y1
    public final int b(Object obj) {
        switch (this.b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                arrayList.getClass();
                return arrayList.size();
            default:
                LinkedHashSet linkedHashSet = (LinkedHashSet) obj;
                linkedHashSet.getClass();
                return linkedHashSet.size();
        }
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        byte b = this.b;
        rji rjiVar = this.c;
        switch (b) {
            case 0:
                break;
        }
        return (z42) rjiVar;
    }

    @Override // defpackage.y1
    public final Object h(Object obj) {
        switch (this.b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                arrayList.getClass();
                return arrayList;
            default:
                LinkedHashSet linkedHashSet = (LinkedHashSet) obj;
                linkedHashSet.getClass();
                return linkedHashSet;
        }
    }

    @Override // defpackage.fz4
    public final void i(int i, Object obj, Object obj2) {
        switch (this.b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                arrayList.getClass();
                arrayList.add(i, obj2);
                break;
            default:
                LinkedHashSet linkedHashSet = (LinkedHashSet) obj;
                linkedHashSet.getClass();
                linkedHashSet.add(obj2);
                break;
        }
    }
}
