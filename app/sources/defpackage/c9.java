package defpackage;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import com.alltrails.alltrails.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class c9 implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Context c;

    public /* synthetic */ c9(Context context, byte b) {
        this.b = b;
        this.c = context;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i;
        byte b = this.b;
        Context context = this.c;
        switch (b) {
            case 0:
                l8 l8Var = (l8) obj;
                l8Var.getClass();
                switch (d9.a[l8Var.ordinal()]) {
                    case 1:
                        i = R.string.accessibility_searchbox_clear;
                        break;
                    case 2:
                        i = R.string.accessibility_searchbox_clear_action;
                        break;
                    case 3:
                        i = R.string.accessibility_textfield_password_toggle_action;
                        break;
                    case 4:
                        i = R.string.accessibility_textfield_password_toggle;
                        break;
                    case 5:
                        i = R.string.accessibility_popover_close;
                        break;
                    case 6:
                        i = R.string.accessibility_popover_close_action;
                        break;
                    case 7:
                        i = R.string.accessibility_fullscreenactionmenu_more_options;
                        break;
                    case 8:
                        i = R.string.accessibility_fullscreenactionmenu_more_options_action;
                        break;
                    case 9:
                        i = R.string.accessibility_bar_graph;
                        break;
                    case 10:
                        i = R.string.accessibility_line_graph;
                        break;
                    case 11:
                        i = R.string.accessibility_slider_start_value;
                        break;
                    case 12:
                        i = R.string.accessibility_slider_end_value;
                        break;
                    case 13:
                        i = R.string.accessibility_contextualactionmenu_expand_action;
                        break;
                    case 14:
                        i = R.string.accessibility_BottomSheet;
                        break;
                    case 15:
                        i = R.string.accessibility_BottomSheetDismissAction;
                        break;
                    case 16:
                        i = R.string.accessibility_bottomsheet_expand;
                        break;
                    case 17:
                        i = R.string.accessibility_bottomsheet_half_expand;
                        break;
                    case 18:
                        i = R.string.accessibility_bottomsheet_collapse;
                        break;
                    case 19:
                        i = R.string.accessibility_bottomsheet_drag_handle;
                        break;
                    default:
                        k530.a();
                        return null;
                }
                String string = context.getString(i);
                string.getClass();
                return string;
            case 1:
                mz9 mz9Var = (mz9) obj;
                mz9Var.getClass();
                return mz9Var.g.H(context);
            case 2:
                Uri uri = (Uri) obj;
                uri.getClass();
                l3j.M(context, uri, 60);
                return Unit.a;
            case 3:
                dol dolVarI = ghj.I(context);
                dolVarI.f((Bundle) obj);
                return dolVarI;
            default:
                String str = (String) obj;
                str.getClass();
                Uri uri2 = Uri.parse(str);
                uri2.getClass();
                l3j.M(context, uri2, 60);
                return Unit.a;
        }
    }
}
