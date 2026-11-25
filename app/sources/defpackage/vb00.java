package defpackage;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.databinding.DataBinderMapperImpl;
import com.alltrails.alltrails.R;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class vb00 extends v4e implements y3e {
    public static final vb00 b = new vb00(3, rb00.class, "inflate", "inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Z)Lcom/alltrails/databinding/TrailMiniCardBinding;", 0);

    @Override // defpackage.y3e
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        LayoutInflater layoutInflater = (LayoutInflater) obj;
        boolean zBooleanValue = ((Boolean) obj3).booleanValue();
        layoutInflater.getClass();
        int i = rb00.E;
        DataBinderMapperImpl dataBinderMapperImpl = z68.a;
        return (rb00) ek20.i(layoutInflater, R.layout.trail_mini_card, (ViewGroup) obj2, zBooleanValue, null);
    }
}
