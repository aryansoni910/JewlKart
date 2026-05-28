package com.example.goldapp.Presentation.UIModule

import com.example.goldapp.Presentation.Shops.Add.ViewModel.AddproductsViewModel
import com.example.goldapp.Presentation.Shops.GetAllCustomDesign.ViewModel.GetCustomDesignViewModel
import com.example.goldapp.Presentation.Shops.GetAllSell.ViewModel.GetAllsellViewModel
import com.example.goldapp.Presentation.Shops.ProductsOrder.ViewModel.AcceptOrderViewModel
import com.example.goldapp.Presentation.Shops.ShopLogin.ViewModel.ShopLoginViewModel
import com.example.goldapp.Presentation.Shops.ShopProfile.ViewModel.ShopProfileViewModel
import com.example.goldapp.Presentation.Shops.ShopSignUp.ViewModel.ShopSignUpViewModel
import com.example.goldapp.Presentation.User.AllShopUser.ViewModel.GetAllShopViewmodel
import com.example.goldapp.Presentation.User.CustomDesign.ViewModel.CustomDesignViewModel
import com.example.goldapp.Presentation.User.GetAllProducts.ViewModel.GetAllProductsViewModel
import com.example.goldapp.Presentation.User.GetCustomDesign.ViewMOdel.UserCustomDesignViewModel
import com.example.goldapp.Presentation.User.ProductOrder.ViewModel.GetProductByIdViewModel
import com.example.goldapp.Presentation.User.Rates.ViewModel.RatesViewModel
import com.example.goldapp.Presentation.User.SellGold.ViewModel.SellViewModel
import com.example.goldapp.Presentation.User.TrackSell.ViewModel.TrackSellViewModel
import com.example.goldapp.Presentation.User.UserLogin.ViewModel.LoginViewModel
import com.example.goldapp.Presentation.User.UserProfile.ViewModel.GetUserDataViewModel
import com.example.goldapp.Presentation.User.UserSignUp.ViewModel.SignUpViewModel
import org.koin.androidx.viewmodel.dsl.viewModel
import org.koin.dsl.module

val uiModule = module {

    viewModel {
        LoginViewModel(
            get(),
        )
    }
    viewModel {
        SignUpViewModel(
            get()
        )

    }

    viewModel {
        ShopLoginViewModel(
            get()
        )
    }
    viewModel {
        ShopSignUpViewModel(
            get()
        )
    }

    viewModel {
        GetUserDataViewModel(
            get(), get(), get()
        )
    }

    viewModel {
        RatesViewModel(get())
    }

    viewModel {
        CustomDesignViewModel(get())
    }

    viewModel {
        GetAllShopViewmodel(get())
    }

    viewModel {
        SellViewModel(get())
    }

    viewModel {
        TrackSellViewModel(get())
    }
    viewModel {
        UserCustomDesignViewModel(get())
    }
    viewModel {
        GetCustomDesignViewModel(get(), get())
    }

    viewModel {
        GetAllsellViewModel(get(), get())
    }
    viewModel {
        ShopProfileViewModel(get(), get(), get())
    }
    viewModel {
        AddproductsViewModel(get())
    }
    viewModel {
        GetAllProductsViewModel(get(), get())
    }
    viewModel {
        AcceptOrderViewModel(get() , get() )
    }
    viewModel {
        GetProductByIdViewModel(get())
    }
}
