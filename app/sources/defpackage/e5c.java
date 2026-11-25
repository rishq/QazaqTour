package defpackage;

import android.view.ViewGroup;
import com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class e5c {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ExtendedFloatingActionButton b;

    public /* synthetic */ e5c(ExtendedFloatingActionButton extendedFloatingActionButton, byte b) {
        this.a = b;
        this.b = extendedFloatingActionButton;
    }

    public final ViewGroup.LayoutParams a() {
        switch (this.a) {
            case 0:
                return new ViewGroup.LayoutParams(-2, -2);
            default:
                ExtendedFloatingActionButton extendedFloatingActionButton = this.b;
                return new ViewGroup.LayoutParams(extendedFloatingActionButton.getCollapsedSize(), extendedFloatingActionButton.getCollapsedSize());
        }
    }

    public final int b() {
        byte b = this.a;
        ExtendedFloatingActionButton extendedFloatingActionButton = this.b;
        switch (b) {
            case 0:
                return extendedFloatingActionButton.A;
            default:
                return extendedFloatingActionButton.getCollapsedPadding();
        }
    }

    public final int c() {
        byte b = this.a;
        ExtendedFloatingActionButton extendedFloatingActionButton = this.b;
        switch (b) {
            case 0:
                return extendedFloatingActionButton.z;
            default:
                return extendedFloatingActionButton.getCollapsedPadding();
        }
    }
}
