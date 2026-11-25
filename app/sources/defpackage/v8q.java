package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.widget.ImageView;
import androidx.databinding.DataBinderMapperImpl;
import com.alltrails.alltrails.R;
import io.netty.handler.codec.http.HttpConstants;
import java.io.File;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class v8q extends vb3 {
    public final /* synthetic */ byte e = 0;
    public final Object f;
    public final Object g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v8q(mnc mncVar, z85 z85Var) {
        super(1L);
        mncVar.getClass();
        z85Var.getClass();
        this.f = mncVar;
        this.g = z85Var;
    }

    @Override // defpackage.ub3
    public final void b(dj20 dj20Var, int i) {
        String strB;
        byte b = this.e;
        Object obj = this.f;
        switch (b) {
            case 0:
                final t3h t3hVar = (t3h) dj20Var;
                t3hVar.getClass();
                ImageView imageView = t3hVar.s;
                View view = t3hVar.d;
                Context context = view.getContext();
                lbq lbqVar = (lbq) obj;
                long j = lbqVar.b;
                ydg ydgVar = obq.a;
                if (j == 0) {
                    strB = null;
                } else {
                    ceg cegVar = ceg.c;
                    ri1.a.getClass();
                    strB = obq.b(j, cegVar, ri1.a(context), z7v.a("VSVyEmxVWhNSCAQKbj1aG3k0ZlRQJWEbbzV0EX85XAs="));
                }
                Context context2 = view.getContext();
                aeg aegVar = aeg.c;
                ri1.a.getClass();
                String strB2 = obq.b(j, aegVar, ri1.a(context2), z7v.a("VSVyEmxVWhNSCAQKbj1aG3k0ZlRQJWEbbzV0EX85XAs="));
                String str = lbqVar.c;
                t3hVar.v.d();
                imageView.setImageDrawable(null);
                if (mbj.h0(str)) {
                    String str2 = strB;
                    File file = new File(str);
                    final byte b2 = 0;
                    oy2.P(imageView, file, new Function0(this) { // from class: u8q
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            byte b3 = b2;
                            t3h t3hVar2 = t3hVar;
                            switch (b3) {
                                case 0:
                                    t3hVar2.v.a();
                                    break;
                                default:
                                    t3hVar2.v.a();
                                    break;
                            }
                            return Unit.a;
                        }
                    }, str2, null, 24);
                } else {
                    String str3 = strB;
                    if (mbj.h0(str3)) {
                        final byte b3 = 1;
                        oy2.R(imageView, new String[]{str3}, strB2, null, null, new Function0(this) { // from class: u8q
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                byte b4 = b3;
                                t3h t3hVar2 = t3hVar;
                                switch (b4) {
                                    case 0:
                                        t3hVar2.v.a();
                                        break;
                                    default:
                                        t3hVar2.v.a();
                                        break;
                                }
                                return Unit.a;
                            }
                        }, null, null, null, null, null, 4060);
                    }
                }
                t3hVar.t.setOnClickListener(new go(this, (byte) 29));
                break;
            case 1:
                j7r j7rVar = (j7r) dj20Var;
                j7rVar.getClass();
                Resources resources = j7rVar.d.getResources();
                oao oaoVar = (oao) obj;
                j7rVar.t.setText(resources.getString(oaoVar.b));
                j7rVar.s.setText(resources.getString(oaoVar.c));
                break;
            default:
                een eenVar = (een) dj20Var;
                eenVar.getClass();
                nen nenVar = new nen(new zqi(new h0x(this, HttpConstants.CR)));
                ((z85) this.g).a(((mnc) obj).o, kf0.NoContent);
                Context context3 = eenVar.d.getContext();
                context3.getClass();
                String string = context3.getString(R.string.my_feed_null_state_title);
                eenVar.w(new pen(R.drawable.illustration_denali_bear, string, sh5.p(context3, R.string.third_party_feed_null_state_message, string), (String) null, context3.getResources().getDimension(R.dimen.profile_feed_null_state_top_margin), context3.getResources().getDimension(R.dimen.feed_null_state_bottom_margin), 24));
                eenVar.v(nenVar);
                break;
        }
    }

    @Override // defpackage.ub3
    public final int j() {
        switch (this.e) {
            case 0:
                return R.layout.item_photo_collection;
            case 1:
                return R.layout.privacy_preference_info;
            default:
                return R.layout.null_state;
        }
    }

    @Override // defpackage.ub3
    public boolean k(ub3 ub3Var) {
        switch (this.e) {
            case 2:
                ub3Var.getClass();
                return ub3Var instanceof sjl;
            default:
                return super.k(ub3Var);
        }
    }

    @Override // defpackage.ub3
    public final dj20 l(View view) {
        switch (this.e) {
            case 0:
                view.getClass();
                int i = t3h.w;
                DataBinderMapperImpl dataBinderMapperImpl = z68.a;
                t3h t3hVar = (t3h) ek20.c(null, view, R.layout.item_photo_collection);
                t3hVar.getClass();
                return t3hVar;
            case 1:
                view.getClass();
                int i2 = j7r.u;
                DataBinderMapperImpl dataBinderMapperImpl2 = z68.a;
                j7r j7rVar = (j7r) ek20.c(null, view, R.layout.privacy_preference_info);
                s7j.U(j7rVar, (l8i) this.g);
                return j7rVar;
            default:
                view.getClass();
                een eenVarU = een.u(view);
                s7j.U(eenVarU, ((mnc) this.f).a());
                return eenVarU;
        }
    }

    public v8q(lbq lbqVar, w9q w9qVar) {
        w9qVar.getClass();
        this.f = lbqVar;
        this.g = w9qVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v8q(oao oaoVar, l8i l8iVar) {
        super(0L);
        oaoVar.getClass();
        this.f = oaoVar;
        this.g = l8iVar;
    }
}
