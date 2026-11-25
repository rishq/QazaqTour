package defpackage;

import android.animation.TypeEvaluator;
import com.mapbox.geojson.Point;
import com.mapbox.maps.EdgeInsets;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class f24 extends e14 {
    public final boolean o;
    public final g14 p;

    public f24(TypeEvaluator typeEvaluator, f14 f14Var, Function1 function1) {
        super(typeEvaluator, f14Var);
        this.o = true;
        if (function1 != null) {
            function1.invoke(this);
        }
        this.p = g14.CENTER;
    }

    @Override // defpackage.e14
    public final g14 k() {
        return this.p;
    }

    @Override // defpackage.e14
    public final Object[] n(Object obj) {
        obj.getClass();
        if (!this.o) {
            return super.n(obj);
        }
        List listC = a.c((Point) obj);
        listC.getClass();
        Object[] objArr = this.e;
        objArr.getClass();
        ArrayList arrayList = new ArrayList(listC.size() + objArr.length);
        arrayList.addAll(listC);
        oz4.x(arrayList, objArr);
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList(jz4.q(10, arrayList));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList3.add(j740.g0((Point) it.next()));
        }
        Iterator it2 = new ykk(arrayList3).iterator();
        while (true) {
            ListIterator listIterator = ((eet) it2).b;
            if (!listIterator.hasPrevious()) {
                Object[] array = new det(arrayList2).toArray(new Point[0]);
                array.getClass();
                return array;
            }
            Point point = (Point) listIterator.previous();
            if (arrayList2.isEmpty()) {
                arrayList2.add(point);
            } else {
                arrayList2.add(j740.e0(point, (Point) CollectionsKt.d0(arrayList2)));
            }
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public f24(f14 f14Var, Function1 function1) {
        this(lwa.d, f14Var, function1);
        EdgeInsets edgeInsets = mwa.a;
    }
}
