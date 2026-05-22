package org.aledul.com.shared.di
import org.aledul.com.shared.core.network.HttpClientFactory
import org.aledul.com.shared.data.remote.api.CustomerApiService
import org.aledul.com.shared.data.remote.api.ProductApiService
import org.aledul.com.shared.data.repository.CustomerRepositoryImpl
import org.aledul.com.shared.data.repository.ProductRepositoryImpl
import org.aledul.com.shared.domain.repository.CustomerRepository
import org.aledul.com.shared.domain.repository.ProductRepository
import org.aledul.com.shared.domain.usecase.customer.CreateCustomerUseCase
import org.aledul.com.shared.domain.usecase.customer.ListCustomerUseCase
import org.aledul.com.shared.domain.usecase.product.CreateProductUseCase
import org.aledul.com.shared.domain.usecase.product.ListProductsUseCase
import org.aledul.com.shared.presentation.customer.create.CreateCustomerViewModel
import org.aledul.com.shared.presentation.customer.list.ListCustomerViewModel
import org.aledul.com.shared.presentation.product.create.CreateProductViewModel
import org.aledul.com.shared.presentation.product.list.ListProductViewModel
import org.koin.dsl.module

val sharedModule = module {
    single { HttpClientFactory.create() }

    single { ProductApiService(get()) }
    single<ProductRepository> { ProductRepositoryImpl(get()) }

    factory { ListProductsUseCase(get()) }
    factory { CreateProductUseCase(get()) }

    factory { ListProductViewModel(get()) }
    factory { CreateProductViewModel(get()) }

    single { CustomerApiService(get()) }
    single<CustomerRepository> {
        CustomerRepositoryImpl(get())
    }

    factory { ListCustomerUseCase(get()) }
    factory { CreateCustomerUseCase(get()) }



    factory { ListCustomerViewModel(get()) }
    factory { CreateCustomerViewModel(get()) }
}