package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.DataBinderMapperImpl;
import com.qazaqtour.qazaqtour.R;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class z68 {
    public static final DataBinderMapperImpl a = new DataBinderMapperImpl();

    public static ek20 a(View view) {
        int i = ek20.n;
        ek20 ek20Var = view != null ? (ek20) view.getTag(R.id.dataBinding) : null;
        if (ek20Var != null) {
            return ek20Var;
        }
        Object tag = view.getTag();
        if (!(tag instanceof String)) {
            k530.l("View is not a binding layout");
            return null;
        }
        DataBinderMapperImpl dataBinderMapperImpl = a;
        int iD = dataBinderMapperImpl.d((String) tag);
        if (iD != 0) {
            return dataBinderMapperImpl.c(view, iD);
        }
        k530.l(rr4.j(tag, "View is not a binding layout. Tag: "));
        return null;
    }

    public static ek20 b(View view) {
        while (view != null) {
            int i = ek20.n;
            ek20 ek20Var = (ek20) view.getTag(R.id.dataBinding);
            if (ek20Var != null) {
                return ek20Var;
            }
            Object tag = view.getTag();
            if (tag instanceof String) {
                String str = (String) tag;
                if (str.startsWith("layout") && str.endsWith("_0")) {
                    char cCharAt = str.charAt(6);
                    int iIndexOf = str.indexOf(47, 7);
                    if (cCharAt != '/') {
                        if (cCharAt == '-' && iIndexOf != -1 && str.indexOf(47, iIndexOf + 1) == -1) {
                            break;
                        }
                    } else if (iIndexOf == -1) {
                        break;
                    }
                }
            }
            Object parent = view.getParent();
            view = parent instanceof View ? (View) parent : null;
        }
        return null;
    }

    public static ek20 c(LayoutInflater layoutInflater, int i, ViewGroup viewGroup, boolean z) {
        boolean z2 = viewGroup != null && z;
        int childCount = z2 ? viewGroup.getChildCount() : 0;
        View viewInflate = layoutInflater.inflate(i, viewGroup, z);
        DataBinderMapperImpl dataBinderMapperImpl = a;
        if (!z2) {
            return dataBinderMapperImpl.c(viewInflate, i);
        }
        int childCount2 = viewGroup.getChildCount();
        int i2 = childCount2 - childCount;
        if (i2 == 1) {
            return dataBinderMapperImpl.c(viewGroup.getChildAt(childCount2 - 1), i);
        }
        View[] viewArr = new View[i2];
        for (int i3 = 0; i3 < i2; i3++) {
            viewArr[i3] = viewGroup.getChildAt(i3 + childCount);
        }
        return dataBinderMapperImpl.b(i, viewArr);
    }
}
