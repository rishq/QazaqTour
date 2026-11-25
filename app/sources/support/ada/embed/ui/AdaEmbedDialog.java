package support.ada.embed.ui;

import android.app.Dialog;
import android.content.Intent;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ImageView;
import androidx.fragment.app.DialogFragment;
import com.qazaqtour.qazaqtour.R;
import defpackage.gp;
import defpackage.k530;
import defpackage.kp;
import defpackage.xwc;
import defpackage.zb;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import support.ada.embed.widget.AdaEmbedView;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lsupport/ada/embed/ui/AdaEmbedDialog;", "Landroidx/fragment/app/DialogFragment;", "<init>", "()V", "ada-embed-appcompat_release"}, k = 1, mv = {1, 4, 0})
public final class AdaEmbedDialog extends DialogFragment {
    public AdaEmbedView r;
    public xwc s;
    public final HashMap t = new HashMap();

    @Override // androidx.fragment.app.Fragment
    public final void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        xwc xwcVar = this.s;
        if (xwcVar != null) {
            xwcVar.a(i, i2, intent);
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setRetainInstance(true);
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.getClass();
        return layoutInflater.inflate(R.layout.ada_dialog, viewGroup, false);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onDetach() {
        super.onDetach();
        xwc xwcVar = this.s;
        if (xwcVar != null) {
            kp kpVar = xwcVar.b;
            if (kpVar != null) {
                kpVar.a.onReceiveValue(null);
            }
            xwcVar.b = null;
        }
        this.s = null;
        AdaEmbedView adaEmbedView = this.r;
        if (adaEmbedView != null) {
            adaEmbedView.setZdChatterAuthCallback(null);
        }
        AdaEmbedView adaEmbedView2 = this.r;
        if (adaEmbedView2 == null) {
            Intrinsics.l("adaView");
            throw null;
        }
        adaEmbedView2.setFilePickerCallback(null);
        AdaEmbedView adaEmbedView3 = this.r;
        if (adaEmbedView3 == null) {
            Intrinsics.l("adaView");
            throw null;
        }
        adaEmbedView3.setZdChatterAuthCallback(null);
        HashMap map = this.t;
        Iterator it = map.entrySet().iterator();
        while (it.hasNext()) {
            String str = (String) ((Map.Entry) it.next()).getKey();
            AdaEmbedView adaEmbedView4 = this.r;
            if (adaEmbedView4 == null) {
                Intrinsics.l("adaView");
                throw null;
            }
            str.getClass();
            adaEmbedView4.m.remove(str);
        }
        map.clear();
    }

    /* JADX WARN: Code duplicated, block: B:11:0x002d  */
    @Override // androidx.fragment.app.Fragment
    public final void onResume() {
        Window window;
        super.onResume();
        Dialog dialog = this.m;
        if (dialog == null || (window = dialog.getWindow()) == null) {
            return;
        }
        View decorView = window.getDecorView();
        decorView.getClass();
        if (decorView.getHeight() == 0) {
            View decorView2 = window.getDecorView();
            decorView2.getClass();
            if (decorView2.getWidth() == 0) {
                window.setWindowAnimations(R.style.AdaSlideAnimation);
            } else {
                window.setWindowAnimations(0);
            }
        } else {
            window.setWindowAnimations(0);
        }
        window.setBackgroundDrawable(new ColorDrawable(-1));
        window.setLayout(-1, -1);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        AdaEmbedView.Settings settings;
        view.getClass();
        super.onViewCreated(view, bundle);
        View viewFindViewById = view.findViewById(R.id.ada_view);
        viewFindViewById.getClass();
        this.r = (AdaEmbedView) viewFindViewById;
        View viewFindViewById2 = view.findViewById(R.id.ada_dismiss_button);
        viewFindViewById2.getClass();
        ImageView imageView = (ImageView) viewFindViewById2;
        AdaEmbedView adaEmbedView = this.r;
        if (adaEmbedView == null) {
            Intrinsics.l("adaView");
            throw null;
        }
        adaEmbedView.setZdChatterAuthCallback(null);
        for (Map.Entry entry : this.t.entrySet()) {
            String str = (String) entry.getKey();
            for (Function1 function1 : (HashSet) entry.getValue()) {
                AdaEmbedView adaEmbedView2 = this.r;
                if (adaEmbedView2 == null) {
                    Intrinsics.l("adaView");
                    throw null;
                }
                str.getClass();
                function1.getClass();
                HashMap map = adaEmbedView2.m;
                Object hashSet = map.get(str);
                if (hashSet == null) {
                    hashSet = new HashSet();
                    map.put(str, hashSet);
                }
                ((HashSet) hashSet).add(function1);
            }
        }
        AdaEmbedView adaEmbedView3 = this.r;
        if (adaEmbedView3 == null) {
            Intrinsics.l("adaView");
            throw null;
        }
        Bundle arguments = getArguments();
        if (arguments == null || (settings = (AdaEmbedView.Settings) arguments.getParcelable("ARGUMENT_SETTINGS")) == null) {
            k530.l("Settings must not be null");
            return;
        }
        adaEmbedView3.b(settings);
        imageView.setOnClickListener(new zb(this, (byte) 1));
        AdaEmbedView adaEmbedView4 = this.r;
        if (adaEmbedView4 == null) {
            Intrinsics.l("adaView");
            throw null;
        }
        adaEmbedView4.setFilePickerCallback(new gp(this, (byte) 1));
    }
}
