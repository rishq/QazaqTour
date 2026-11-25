package com.google.android.material.theme;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatCheckBox;
import androidx.appcompat.widget.AppCompatRadioButton;
import androidx.appcompat.widget.AppCompatTextView;
import com.google.android.material.button.MaterialButton;
import defpackage.bb20;
import defpackage.clk;
import defpackage.cmk;
import defpackage.j740;
import defpackage.llk;
import defpackage.nk1;
import defpackage.pk1;
import defpackage.um1;
import defpackage.uvr;
import defpackage.zlk;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public class MaterialComponentsViewInflater extends um1 {
    @Override // defpackage.um1
    public final nk1 a(Context context, AttributeSet attributeSet) {
        return new clk(context, attributeSet);
    }

    @Override // defpackage.um1
    public final pk1 b(Context context, AttributeSet attributeSet) {
        return new MaterialButton(context, attributeSet);
    }

    @Override // defpackage.um1
    public final AppCompatCheckBox c(Context context, AttributeSet attributeSet) {
        return new llk(context, attributeSet);
    }

    @Override // defpackage.um1
    public final AppCompatRadioButton d(Context context, AttributeSet attributeSet) {
        return new zlk(context, attributeSet);
    }

    @Override // defpackage.um1
    public final AppCompatTextView e(Context context, AttributeSet attributeSet) {
        cmk cmkVar = new cmk(j740.f0(context, attributeSet, R.attr.textViewStyle, 0), attributeSet, R.attr.textViewStyle);
        Context context2 = cmkVar.getContext();
        if (bb20.w0(context2, com.qazaqtour.qazaqtour.R.attr.textAppearanceLineHeightEnabled, true)) {
            Resources.Theme theme = context2.getTheme();
            int[] iArr = uvr.B;
            TypedArray typedArrayObtainStyledAttributes = theme.obtainStyledAttributes(attributeSet, iArr, R.attr.textViewStyle, 0);
            int iG = cmk.g(context2, typedArrayObtainStyledAttributes, 1, 2);
            typedArrayObtainStyledAttributes.recycle();
            if (iG == -1) {
                TypedArray typedArrayObtainStyledAttributes2 = theme.obtainStyledAttributes(attributeSet, iArr, R.attr.textViewStyle, 0);
                int resourceId = typedArrayObtainStyledAttributes2.getResourceId(0, -1);
                typedArrayObtainStyledAttributes2.recycle();
                if (resourceId != -1) {
                    TypedArray typedArrayObtainStyledAttributes3 = theme.obtainStyledAttributes(resourceId, uvr.A);
                    int iG2 = cmk.g(cmkVar.getContext(), typedArrayObtainStyledAttributes3, 1, 2);
                    typedArrayObtainStyledAttributes3.recycle();
                    if (iG2 >= 0) {
                        cmkVar.setLineHeight(iG2);
                    }
                }
            }
        }
        return cmkVar;
    }
}
