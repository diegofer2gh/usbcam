package com.ankai.coreadas.draw;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import com.ankai.coreadas.ProcessResult;

/* JADX INFO: loaded from: classes.dex */
public abstract class BaseDraw extends FrameLayout {

    /* JADX INFO: renamed from: com.ankai.coreadas.draw.BaseDraw$a */
    public interface InterfaceC0200a {
    }

    public BaseDraw(Context context) {
        super(context);
    }

    /* JADX INFO: renamed from: a */
    public abstract void m550a();

    /* JADX INFO: renamed from: a */
    public abstract void m551a(boolean z);

    public void setAdjustCallback(InterfaceC0200a interfaceC0200a) {
    }

    public abstract void setDrawResult(ProcessResult processResult);

    public BaseDraw(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
