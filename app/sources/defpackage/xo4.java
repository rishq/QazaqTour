package defpackage;

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import androidx.appcompat.widget.SearchView;
import com.google.android.material.textfield.TextInputLayout;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class xo4 implements TextWatcher {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;

    public /* synthetic */ xo4(Object obj, byte b) {
        this.b = b;
        this.c = obj;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        String string;
        byte b = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                dp4 dp4Var = (dp4) obj;
                if (dp4Var.a.getSuffixText() == null) {
                    dp4Var.d(dp4Var.e());
                    break;
                }
                break;
            case 1:
                break;
            case 2:
                TextInputLayout textInputLayout = (TextInputLayout) obj;
                textInputLayout.t(!textInputLayout.f2, false);
                if (textInputLayout.m) {
                    textInputLayout.m(editable.length());
                }
                if (textInputLayout.t) {
                    textInputLayout.u(editable.length());
                }
                break;
            case 3:
                break;
            default:
                acr acrVar = (acr) obj;
                if (editable == null || (string = editable.toString()) == null) {
                    string = "";
                }
                acrVar.mo44trySendJP2dKIU(string);
                break;
        }
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        switch (this.b) {
            case 0:
            case 1:
            case 2:
            case 3:
                break;
            default:
                charSequence.getClass();
                break;
        }
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        byte b = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                break;
            case 1:
                SearchView searchView = (SearchView) obj;
                Editable text = searchView.q.getText();
                searchView.y1 = text;
                boolean zIsEmpty = TextUtils.isEmpty(text);
                searchView.v(!zIsEmpty);
                int i4 = 8;
                if (searchView.W && !searchView.P && zIsEmpty) {
                    searchView.v.setVisibility(8);
                    i4 = 0;
                }
                searchView.x.setVisibility(i4);
                searchView.r();
                searchView.u();
                if (searchView.L != null && !TextUtils.equals(charSequence, searchView.i1)) {
                    searchView.L.d(charSequence.toString());
                }
                searchView.i1 = charSequence.toString();
                break;
            case 2:
                break;
            case 3:
                yzg yzgVar = (yzg) obj;
                if (yzgVar != null) {
                    yzgVar.s();
                }
                break;
            default:
                charSequence.getClass();
                break;
        }
    }

    private final void a(Editable editable) {
    }

    private final void b(Editable editable) {
    }

    private final void c(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void d(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void e(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void f(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void g(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void h(int i, int i2, int i3, CharSequence charSequence) {
    }
}
