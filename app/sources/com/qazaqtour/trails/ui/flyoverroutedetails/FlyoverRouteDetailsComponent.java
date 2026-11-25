package com.qazaqtour.trails.ui.flyoverroutedetails;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.qazaqtour.qazaqtour.R;
import defpackage.ovr;
import defpackage.pkd;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class FlyoverRouteDetailsComponent extends FrameLayout {
    public pkd b;

    /* JADX WARN: Illegal instructions before constructor call */
    public FlyoverRouteDetailsComponent(Context context, AttributeSet attributeSet, int i) {
        attributeSet = (i & 2) != 0 ? null : attributeSet;
        context.getClass();
        super(context, attributeSet, 0, 0);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, ovr.a, 0, 0);
        typedArrayObtainStyledAttributes.getClass();
        pkd pkdVar = new pkd(String.valueOf(typedArrayObtainStyledAttributes.getString(3)), String.valueOf(typedArrayObtainStyledAttributes.getString(2)), String.valueOf(typedArrayObtainStyledAttributes.getString(1)), String.valueOf(typedArrayObtainStyledAttributes.getString(0)));
        typedArrayObtainStyledAttributes.recycle();
        setProps(pkdVar);
        LayoutInflater.from(context).inflate(getLayout(), (ViewGroup) this, true);
        a();
    }

    public final void a() {
        ((TextView) findViewById(R.id.title_trail_length)).setText(m64getProps().a);
        ((TextView) findViewById(R.id.title_elevation_gain)).setText(m64getProps().b);
        ((TextView) findViewById(R.id.content_trail_length)).setText(m64getProps().c);
        ((TextView) findViewById(R.id.content_trail_length_hidden)).setText(new Regex("\\d").replace(m64getProps().c, "0"));
        ((TextView) findViewById(R.id.content_elevation_gain)).setText(m64getProps().d);
        ((TextView) findViewById(R.id.content_elevation_gain_hidden)).setText(new Regex("\\d").replace(m64getProps().d, "0"));
    }

    public int getLayout() {
        return R.layout.trail_component_flyover_route_details;
    }

    /* JADX INFO: renamed from: getProps, reason: collision with other method in class */
    public pkd m64getProps() {
        pkd pkdVar = this.b;
        if (pkdVar != null) {
            return pkdVar;
        }
        Intrinsics.l("props");
        throw null;
    }

    public /* bridge */ void setProps(Object obj) {
        setProps((pkd) obj);
    }

    public void setProps(pkd pkdVar) {
        pkdVar.getClass();
        this.b = pkdVar;
    }

    public /* bridge */ Object getProps() {
        return m64getProps();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FlyoverRouteDetailsComponent(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 12);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FlyoverRouteDetailsComponent(Context context) {
        this(context, null, 14);
        context.getClass();
    }
}
