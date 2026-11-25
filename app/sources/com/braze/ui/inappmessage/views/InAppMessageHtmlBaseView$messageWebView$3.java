package com.braze.ui.inappmessage.views;

import defpackage.d6e;
import defpackage.unh;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 6, 0}, xi = 48)
public final class InAppMessageHtmlBaseView$messageWebView$3 extends unh implements Function0<String> {
    final /* synthetic */ int $webViewViewId;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InAppMessageHtmlBaseView$messageWebView$3(int i) {
        super(0);
        this.$webViewViewId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return d6e.q(new StringBuilder("findViewById for "), " returned null. Returning null for WebView.", this.$webViewViewId);
    }
}
