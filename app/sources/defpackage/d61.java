package defpackage;

import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.a;
import androidx.fragment.app.y;
import com.mapbox.common.Cancelable;
import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;
import java.util.Set;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class d61 implements fj9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ d61(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    @Override // defpackage.fj9
    public final void dispose() {
        byte b = this.a;
        byte b2 = 1;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.c;
        Object obj4 = this.b;
        switch (b) {
            case 0:
                y yVar = (y) obj4;
                Fragment fragment = (Fragment) obj3;
                ((wyd) obj2).a.setValue(yVar.h0(fragment));
                if (((zks) obj).b) {
                    a aVar = new a(yVar);
                    aVar.m(fragment);
                    if (!aVar.g) {
                        aVar.h = false;
                        aVar.r.A(aVar, true);
                    } else {
                        k530.f("This transaction is already being added to the back stack");
                    }
                } else if (!yVar.T()) {
                    a aVar2 = new a(yVar);
                    aVar2.m(fragment);
                    aVar2.i();
                }
                break;
            case 1:
                boolean zRemove = ((Set) obj4).remove(obj3);
                if (!((Set) obj2).contains(obj3) && zRemove) {
                    List list = (List) ((uhl) obj).getValue();
                    if (!(list instanceof RandomAccess)) {
                        Iterator it = CollectionsKt.v0(list).iterator();
                        while (it.hasNext()) {
                            ((onl) it.next()).a.invoke(obj3);
                        }
                    } else {
                        int size = list.size() - 1;
                        if (size >= 0) {
                            while (true) {
                                int i = size - 1;
                                ((onl) list.get(size)).a.invoke(obj3);
                                if (i >= 0) {
                                    size = i;
                                }
                            }
                        }
                    }
                    break;
                }
                break;
            case 2:
                ((Cancelable) obj4).cancel();
                ln1.f0((to6) obj2, null, null, new zsj((khc) obj3, (obk) obj, null, b2), 3);
                break;
            default:
                ((m7i) obj4).c((cxd) obj3);
                ((Context) obj2).unregisterComponentCallbacks((lek) obj);
                break;
        }
    }
}
