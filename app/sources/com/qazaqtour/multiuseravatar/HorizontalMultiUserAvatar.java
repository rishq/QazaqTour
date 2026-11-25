package com.qazaqtour.multiuseravatar;

import android.content.Context;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Space;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.qazaqtour.qazaqtour.R;
import defpackage.h7z;
import defpackage.iz4;
import defpackage.j740;
import defpackage.k530;
import defpackage.myh;
import defpackage.oy2;
import defpackage.qfl;
import defpackage.s7c;
import defpackage.v2y;
import defpackage.wpd;
import java.util.List;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class HorizontalMultiUserAvatar extends LinearLayout {
    public final v2y b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HorizontalMultiUserAvatar(Context context, AttributeSet attributeSet) {
        super(j740.f0(context, attributeSet, R.attr.multiUserAvatarStyle, R.style.MultiUserAvatar), attributeSet);
        context.getClass();
        this.b = myh.b(new s7c(this, (byte) 25));
    }

    public static final qfl a(HorizontalMultiUserAvatar horizontalMultiUserAvatar) {
        View viewInflate = LayoutInflater.from(horizontalMultiUserAvatar.getContext()).inflate(R.layout.multi_user_avatar_horizontal, (ViewGroup) horizontalMultiUserAvatar, false);
        horizontalMultiUserAvatar.addView(viewInflate);
        int i = R.id.and_others_text;
        TextView textView = (TextView) h7z.a(viewInflate, R.id.and_others_text);
        if (textView != null) {
            i = R.id.followed_by_text;
            TextView textView2 = (TextView) h7z.a(viewInflate, R.id.followed_by_text);
            if (textView2 != null) {
                i = R.id.image1;
                ImageView imageView = (ImageView) h7z.a(viewInflate, R.id.image1);
                if (imageView != null) {
                    i = R.id.image2;
                    ImageView imageView2 = (ImageView) h7z.a(viewInflate, R.id.image2);
                    if (imageView2 != null) {
                        i = R.id.image3;
                        ImageView imageView3 = (ImageView) h7z.a(viewInflate, R.id.image3);
                        if (imageView3 != null) {
                            i = R.id.space1;
                            if (((Space) h7z.a(viewInflate, R.id.space1)) != null) {
                                i = R.id.space2;
                                if (((Space) h7z.a(viewInflate, R.id.space2)) != null) {
                                    i = R.id.username_text;
                                    TextView textView3 = (TextView) h7z.a(viewInflate, R.id.username_text);
                                    if (textView3 != null) {
                                        return new qfl((ConstraintLayout) viewInflate, textView, textView2, imageView, imageView2, imageView3, textView3);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        k530.j("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i)));
        return null;
    }

    private final qfl getBinding() {
        return (qfl) this.b.getValue();
    }

    public final void setFollowersText(wpd wpdVar) {
        wpdVar.getClass();
        getBinding().c.setText(wpdVar.a);
        getBinding().g.setText(wpdVar.b);
        getBinding().b.setText(wpdVar.c);
    }

    public final void setUserProfileImages(List<String> list) {
        list.getClass();
        ConstraintLayout constraintLayout = getBinding().a;
        constraintLayout.getClass();
        int i = 0;
        constraintLayout.setVisibility(!list.isEmpty() ? 0 : 8);
        List listF0 = CollectionsKt.F0(3, list);
        getBinding().e.setVisibility(listF0.size() >= 2 ? 0 : 8);
        getBinding().f.setVisibility(listF0.size() >= 3 ? 0 : 8);
        List listJ = iz4.j(getBinding().d, getBinding().e, getBinding().f);
        TypedValue typedValue = new TypedValue();
        getContext().getTheme().resolveAttribute(R.attr.denaliColorBackgroundPrimary, typedValue, true);
        for (Object obj : listF0) {
            int i2 = i + 1;
            if (i < 0) {
                iz4.p();
                throw null;
            }
            Object obj2 = listJ.get(i);
            obj2.getClass();
            oy2.T((ImageView) obj2, (String) obj, getResources().getDimension(R.dimen.avatar_border_width), typedValue.data);
            i = i2;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HorizontalMultiUserAvatar(Context context) {
        super(context);
        context.getClass();
        this.b = myh.b(new s7c(this, (byte) 25));
    }
}
