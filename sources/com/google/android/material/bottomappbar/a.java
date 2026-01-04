package com.google.android.material.bottomappbar;

import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.bottomappbar.BottomAppBar;
import com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.syrstore.buds3prosamsung.R;
import o1.M;

public final class a implements View.OnLayoutChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ BottomAppBar.Behavior f4408a;

    public a(BottomAppBar.Behavior behavior) {
        this.f4408a = behavior;
    }

    public void onLayoutChange(View view, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
        BottomAppBar.Behavior behavior = this.f4408a;
        BottomAppBar bottomAppBar = (BottomAppBar) behavior.f4403k.get();
        if (bottomAppBar == null || (!(view instanceof FloatingActionButton) && !(view instanceof ExtendedFloatingActionButton))) {
            view.removeOnLayoutChangeListener(this);
            return;
        }
        int height = view.getHeight();
        if (view instanceof FloatingActionButton) {
            FloatingActionButton floatingActionButton = (FloatingActionButton) view;
            Rect rect = behavior.f4402j;
            floatingActionButton.getMeasuredContentRect(rect);
            int height2 = rect.height();
            bottomAppBar.H(height2);
            bottomAppBar.setFabCornerSize(floatingActionButton.getShapeAppearanceModel().f7368e.a(new RectF(rect)));
            height = height2;
        }
        CoordinatorLayout.b bVar = (CoordinatorLayout.b) view.getLayoutParams();
        if (behavior.f4404l == 0) {
            if (bottomAppBar.f4384d0 == 1) {
                bVar.bottomMargin = bottomAppBar.getBottomInset() + (bottomAppBar.getResources().getDimensionPixelOffset(R.dimen.mtrl_bottomappbar_fab_bottom_margin) - ((view.getMeasuredHeight() - height) / 2));
            }
            bVar.leftMargin = bottomAppBar.getLeftInset();
            bVar.rightMargin = bottomAppBar.getRightInset();
            boolean c3 = M.c(view);
            int i10 = bottomAppBar.f4385e0;
            if (c3) {
                bVar.leftMargin += i10;
            } else {
                bVar.rightMargin += i10;
            }
        }
        int i11 = BottomAppBar.f4377v0;
        bottomAppBar.G();
    }
}
