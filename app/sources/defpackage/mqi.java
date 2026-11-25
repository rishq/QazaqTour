package defpackage;

import android.content.res.Resources;
import com.qazaqtour.qazaqtour.R;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public abstract class mqi {
    public static final String a(List list, Resources resources, h220 h220Var, boolean z) {
        ArrayList arrayList;
        Object next;
        ArrayList arrayList2 = h220Var.d;
        if (z) {
            HashSet hashSet = new HashSet();
            arrayList = new ArrayList();
            for (Object obj : arrayList2) {
                if (hashSet.add(Long.valueOf(((b40) obj).getLocalId()))) {
                    arrayList.add(obj);
                }
            }
        } else {
            HashSet hashSet2 = new HashSet();
            ArrayList<b40> arrayList3 = new ArrayList();
            for (Object obj2 : arrayList2) {
                if (hashSet2.add(Long.valueOf(((b40) obj2).getLocalId()))) {
                    arrayList3.add(obj2);
                }
            }
            arrayList = new ArrayList();
            for (b40 b40Var : arrayList3) {
                Iterator it = list.iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (((b40) next).getRemoteId() != b40Var.getRemoteId());
                b40 b40Var2 = (b40) next;
                if (b40Var2 != null) {
                    arrayList.add(b40Var2);
                }
            }
        }
        ArrayList arrayList4 = new ArrayList();
        Integer num = h220Var.a.getItemCountBreakdown().get(r020.b.Trail);
        int iIntValue = num != null ? num.intValue() : 0;
        if (iIntValue > 0) {
            String quantityString = resources.getQuantityString(R.plurals.list_item_trail_count, iIntValue, Integer.valueOf(iIntValue));
            quantityString.getClass();
            arrayList4.add(quantityString);
        }
        String strB = b(arrayList, resources);
        if (strB.length() > 0) {
            arrayList4.add(strB);
        }
        Integer num2 = h220Var.a.getItemCountBreakdown().get(r020.b.Recording);
        int iIntValue2 = num2 != null ? num2.intValue() : 0;
        if (iIntValue2 > 0) {
            String quantityString2 = resources.getQuantityString(R.plurals.list_item_recording_count, iIntValue2, Integer.valueOf(iIntValue2));
            quantityString2.getClass();
            arrayList4.add(quantityString2);
        }
        String string = resources.getString(R.string.list_item_type_separator);
        string.getClass();
        return CollectionsKt.b0(arrayList4, string, null, null, null, 62);
    }

    public static final String b(List list, Resources resources) {
        resources.getClass();
        List list2 = list;
        int i = 0;
        if (!(list2 instanceof Collection) || !list2.isEmpty()) {
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                if (((b40) it.next()).hasPopulatedRoutes() && (i = i + 1) < 0) {
                    iz4.o();
                    throw null;
                }
            }
        }
        int size = list.size() - i;
        String quantityString = resources.getQuantityString(R.plurals.custom_routes_list_item_description, i, Integer.valueOf(i));
        quantityString.getClass();
        String quantityString2 = resources.getQuantityString(R.plurals.custom_routes_map_list_item_description, size, Integer.valueOf(size));
        quantityString2.getClass();
        if (i <= 0 || size <= 0) {
            if (i <= 0 || size != 0) {
                return (i != 0 || size <= 0) ? "" : quantityString2;
            }
            return quantityString;
        }
        List listJ = iz4.j(quantityString, quantityString2);
        String string = resources.getString(R.string.list_item_type_separator);
        string.getClass();
        return CollectionsKt.b0(listJ, string, null, null, null, 62);
    }
}
