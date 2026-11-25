package defpackage;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class kt extends ie9 {
    public final /* synthetic */ byte a;
    public final List b;
    public final List c;

    public kt(List list, List list2, byte b) {
        this.a = b;
        list.getClass();
        switch (b) {
            case 1:
                this.b = list;
                this.c = list2;
                break;
            case 2:
                list2.getClass();
                this.b = list;
                this.c = list2;
                break;
            case 3:
                this.b = list;
                this.c = list2;
                break;
            default:
                this.b = list;
                this.c = list2;
                break;
        }
    }

    @Override // defpackage.ie9
    public final boolean areContentsTheSame(int i, int i2) {
        byte b = this.a;
        List list = this.c;
        List list2 = this.b;
        switch (b) {
            case 0:
                return Intrinsics.f((qt) list2.get(i), (qt) list.get(i2));
            case 1:
                jis jisVar = (jis) list2.get(i);
                jis jisVar2 = (jis) list.get(i2);
                return Intrinsics.f(jisVar.b, jisVar2.b) && jisVar.d.equals(jisVar2.d);
            case 2:
                return Intrinsics.f((l7v) list2.get(i), (l7v) list.get(i2));
            case 3:
                return Intrinsics.f(list2.get(i), list.get(i2));
            default:
                return ((a8k) ((ArrayList) list2).get(i)).equals(((ArrayList) list).get(i2));
        }
    }

    /* JADX WARN: Code duplicated, block: B:51:0x00e5  */
    @Override // defpackage.ie9
    public final boolean areItemsTheSame(int i, int i2) {
        byte b = this.a;
        List list = this.b;
        List list2 = this.c;
        switch (b) {
            case 0:
                qt qtVar = (qt) list2.get(i2);
                qt qtVar2 = (qt) list.get(i);
                if (qtVar == null) {
                    k530.a();
                } else if (qtVar instanceof nt) {
                    if (qtVar2 instanceof nt) {
                        nt ntVar = (nt) qtVar;
                        Long l = ntVar.c;
                        return !hzg.J(l) ? Intrinsics.f(ntVar.d, ((nt) qtVar2).d) : Intrinsics.f(l, ((nt) qtVar2).c);
                    }
                } else if (qtVar instanceof ot) {
                    if ((qtVar2 instanceof ot) && ((ot) qtVar).c == ((ot) qtVar2).c) {
                        return true;
                    }
                } else {
                    if (qtVar instanceof mt) {
                        return qtVar2 instanceof mt;
                    }
                    if (!(qtVar instanceof pt)) {
                        k530.a();
                    } else if ((qtVar2 instanceof pt) && i == i2) {
                        return true;
                    }
                }
                return false;
            case 1:
                return i == i2;
            case 2:
                return Intrinsics.f(list.get(i), list2.get(i2));
            case 3:
                return ((u2w) list.get(i)).a.equals(((u2w) list2.get(i2)).a);
            default:
                ArrayList arrayList = (ArrayList) list2;
                ArrayList arrayList2 = (ArrayList) list;
                if (((a8k) arrayList2.get(i)).getRemoteId() == 0 && ((a8k) arrayList.get(i2)).getRemoteId() == 0) {
                    if (((a8k) arrayList2.get(i)).getLocalId() == ((a8k) arrayList.get(i2)).getLocalId()) {
                        return true;
                    }
                } else if (((a8k) arrayList2.get(i)).getRemoteId() == ((a8k) arrayList.get(i2)).getRemoteId()) {
                    return true;
                }
                return false;
        }
    }

    @Override // defpackage.ie9
    public final int getNewListSize() {
        byte b = this.a;
        List list = this.c;
        switch (b) {
            case 0:
                return list.size();
            case 1:
                return list.size();
            case 2:
                return list.size();
            case 3:
                return list.size();
            default:
                return ((ArrayList) list).size();
        }
    }

    @Override // defpackage.ie9
    public final int getOldListSize() {
        byte b = this.a;
        List list = this.b;
        switch (b) {
            case 0:
                return list.size();
            case 1:
                return list.size();
            case 2:
                return list.size();
            case 3:
                return list.size();
            default:
                return ((ArrayList) list).size();
        }
    }

    public kt(ArrayList arrayList, ArrayList arrayList2) {
        this.a = (byte) 4;
        this.b = arrayList;
        this.c = arrayList2;
    }
}
