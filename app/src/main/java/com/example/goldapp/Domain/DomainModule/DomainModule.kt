package com.example.goldapp.Domain.DomainModule

import com.example.goldapp.Data.RepoImpl.RepoImpl
import com.example.goldapp.Domain.Repo.Repo
import com.example.goldapp.Domain.UseCase.GetAllCustomDesign
import com.example.goldapp.Domain.UseCase.GetAllProductsUseCase
import com.example.goldapp.Domain.UseCase.GetAllProducytByIdUseCase
import com.example.goldapp.Domain.UseCase.GetAllSellUseCase
import com.example.goldapp.Domain.UseCase.GetUserBYdata
import com.example.goldapp.Domain.UseCase.GetallShopUserUseCase
import com.example.goldapp.Domain.UseCase.LogoutUseCase
import com.example.goldapp.Domain.UseCase.ProductsUseCase
import com.example.goldapp.Domain.UseCase.RatesUseCase
import com.example.goldapp.Domain.UseCase.SellUseCase
import com.example.goldapp.Domain.UseCase.ShopLogoutUseCase
import com.example.goldapp.Domain.UseCase.ShopProfileUseCase
import com.example.goldapp.Domain.UseCase.ShopSignInUseCas
import com.example.goldapp.Domain.UseCase.ShopSignUpUsecase
import com.example.goldapp.Domain.UseCase.SignInUseCase
import com.example.goldapp.Domain.UseCase.SignUpUseCase
import com.example.goldapp.Domain.UseCase.UpdateGetAllCustomDesign
import com.example.goldapp.Domain.UseCase.UpdateGetProductsUseCase
import com.example.goldapp.Domain.UseCase.UpdateShopUseCase
import com.example.goldapp.Domain.UseCase.UpdateUserdataUseCase
import com.example.goldapp.Domain.UseCase.UserCustomDesignUseCase
import com.example.goldapp.Domain.UseCase.acceptorder
import com.example.goldapp.Domain.UseCase.accpetordershowUseCase
import com.example.goldapp.Domain.UseCase.getUserCustomDesignUseCase
import com.example.goldapp.Domain.UseCase.trackSellGoldUseCase
import com.example.goldapp.Domain.UseCase.updategetallsellUsecase
import com.example.goldapp.Presentation.Shops.ShopProfile.ViewModel.UpdateShopState
import org.koin.dsl.module

val domainmodule = module {
    single<Repo> {
        RepoImpl(get())
    }

    single {
        SignInUseCase(get()) // inject repo
    }

    single {
        SignUpUseCase(get())   // ✅ ADD THIS
    }

    single {
        ShopSignUpUsecase(get())
    }

    single {
        ShopSignInUseCas(get())

    }

    single {
        GetUserBYdata(get  ())
    }

    single {
        LogoutUseCase(get())
    }

    single {
        UpdateUserdataUseCase(get())
    }

    single {
        RatesUseCase(get())
    }

    single {
        UserCustomDesignUseCase(get())
    }

    single {
        GetallShopUserUseCase(get())
    }

    single {
        SellUseCase(get())
    }

    single {
        trackSellGoldUseCase(get())
    }
    single {
        getUserCustomDesignUseCase(get())
    }

    single {
        updategetallsellUsecase(get())
    }
    single {
        GetAllSellUseCase(get())
    }
    single {
        GetAllCustomDesign(get())
    }
    single {
        UpdateGetAllCustomDesign(get())
    }
    single {
        ShopProfileUseCase(get())
    }
    single {
        ShopLogoutUseCase(get())
    }
    single {
        UpdateShopUseCase(get())
    }
    single {
        ProductsUseCase(get())
    }
    single {
        GetAllProductsUseCase(get())
    }
    single {
        UpdateGetProductsUseCase(get())
    }
    single {
        acceptorder(get())
    }
    single {
        accpetordershowUseCase(get())
    }
    single {
        GetAllProducytByIdUseCase(get())
    }
}