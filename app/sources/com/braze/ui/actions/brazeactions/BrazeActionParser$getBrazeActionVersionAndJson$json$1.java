package com.braze.ui.actions.brazeactions;

import ch.qos.logback.core.CoreConstants;
import defpackage.u;
import defpackage.unh;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 6, 0}, xi = 48)
public final class BrazeActionParser$getBrazeActionVersionAndJson$json$1 extends unh implements Function0<String> {
    final /* synthetic */ String $encodedAction;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BrazeActionParser$getBrazeActionVersionAndJson$json$1(String str) {
        super(0);
        this.$encodedAction = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return u.o(new StringBuilder("Failed to decode action into json. Action:\n'"), this.$encodedAction, CoreConstants.SINGLE_QUOTE_CHAR);
    }
}
