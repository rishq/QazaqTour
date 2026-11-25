package defpackage;

import android.view.View;
import androidx.databinding.library.baseAdapters.DataBinderMapperImpl;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class h68 {
    public List a() {
        return Collections.EMPTY_LIST;
    }

    public ek20 b(int i, View[] viewArr) {
        if (viewArr.length != 0 && DataBinderMapperImpl.a.get(i) > 0 && viewArr[0].getTag() == null) {
            k530.m("view must have a tag");
        }
        return null;
    }

    public ek20 c(View view, int i) {
        if (DataBinderMapperImpl.a.get(i) <= 0 || view.getTag() != null) {
            return null;
        }
        k530.m("view must have a tag");
        return null;
    }

    public int d(String str) {
        Integer num = (Integer) x68.a.get(str);
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }
}
