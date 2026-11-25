package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.alltrails.alltrails.R;
import com.alltrails.snackbar.SnackbarView;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public abstract class zxd extends ek20 {
    public final SnackbarView s;
    public final RecyclerView t;

    public zxd(y68 y68Var, View view, SnackbarView snackbarView, RecyclerView recyclerView) {
        super(y68Var, view, 0);
        this.s = snackbarView;
        this.t = recyclerView;
    }

    public static zxd u(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        return (zxd) z68.c(layoutInflater, R.layout.fragment_privacy_preference, viewGroup, false);
    }
}
