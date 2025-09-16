declare namespace API {
  type BaseResponseBoolean_ = {
    code?: number;
    data?: boolean;
    message?: string;
  };

  type BaseResponseCarousel_ = {
    code?: number;
    data?: Carousel;
    message?: string;
  };

  type BaseResponseListCategory_ = {
    code?: number;
    data?: Category[];
    message?: string;
  };

  type BaseResponseLoginUserVO_ = {
    code?: number;
    data?: LoginUserVO;
    message?: string;
  };

  type BaseResponseLong_ = {
    code?: number;
    data?: number;
    message?: string;
  };

  type BaseResponsePageBreedVO_ = {
    code?: number;
    data?: PageBreedVO_;
    message?: string;
  };

  type BaseResponsePageCarousel_ = {
    code?: number;
    data?: PageCarousel_;
    message?: string;
  };

  type BaseResponsePageUserVO_ = {
    code?: number;
    data?: PageUserVO_;
    message?: string;
  };

  type BaseResponseString_ = {
    code?: number;
    data?: string;
    message?: string;
  };

  type BaseResponseUser_ = {
    code?: number;
    data?: User;
    message?: string;
  };

  type BaseResponseUserVO_ = {
    code?: number;
    data?: UserVO;
    message?: string;
  };

  type BaseResponsePetVO = {
    code?: number;
    data?: PetVO;
    message?: string;
  };

  type BaseResponsePagePetVO = {
    code?: number;
    data?: PagePetVO;
    message?: string;
  };

  type BaseResponseLong = {
    code?: number;
    data?: number;
    message?: string;
  };

  type BaseResponseBoolean = {
    code?: number;
    data?: boolean;
    message?: string;
  };

  type BreedDTO = {
    avatar?: string;
    beginner?: boolean;
    careLevel?: string;
    careTip?: string[];
    category?: string;
    characteristics?: string;
    description?: string;
    healthNote?: string;
    id?: number;
    lifespan?: string;
    name?: string;
    size?: string;
    temperament?: string;
  };

  type BreedVO = {
    avatar?: string;
    beginner?: number;
    careLevel?: string;
    careTip?: string[];
    category?: string;
    characteristics?: string;
    description?: string;
    healthNote?: string;
    id?: number;
    lifespan?: string;
    name?: string;
    size?: string;
    temperament?: string;
  };

  type Carousel = {
    createTime?: string;
    description?: string;
    id?: number;
    isDeleted?: number;
    picture?: string;
    title?: string;
    updateTime?: string;
  };

  type Category = {
    code?: string;
    createTime?: string;
    description?: string;
    icon?: string;
    id?: number;
    isDeleted?: number;
    name?: string;
    type?: string;
    updateTime?: string;
  };

  type deleteBreedUsingDELETEParams = {
    /** id */
    id: number;
  };

  type deleteCarouselUsingDELETEParams = {
    /** id */
    id: number;
  };

  type deleteCategoryUsingDELETEParams = {
    /** id */
    id: number;
  };

  type DeleteRequest = {
    id?: number;
  };

  type getCarouselByIdUsingGETParams = {
    /** id */
    id: number;
  };

  type getUserByIdUsingGETParams = {
    /** id */
    id?: number;
  };

  type getUserVOByIdUsingGETParams = {
    /** id */
    id?: number;
  };

  type listUserVOByPageUsingGETParams = {
    current?: number;
    pageSize?: number;
  };

  type LoginUserVO = {
    avatar?: string;
    createTime?: string;
    email?: string;
    id?: number;
    phone?: string;
    role?: string;
    status?: string;
    updateTime?: string;
    userAccount?: string;
    userName?: string;
  };

  type PageBreedVO_ = {
    current?: number;
    pages?: number;
    records?: BreedVO[];
    size?: number;
    total?: number;
  };

  type PageCarousel_ = {
    current?: number;
    pages?: number;
    records?: Carousel[];
    size?: number;
    total?: number;
  };

  type PageUserVO_ = {
    current?: number;
    pages?: number;
    records?: UserVO[];
    size?: number;
    total?: number;
  };

  type testDownloadFileUsingGETParams = {
    /** filepath */
    filepath?: string;
  };

  type User = {
    avatar?: string;
    createTime?: string;
    email?: string;
    id?: number;
    isDeleted?: number;
    password?: string;
    phone?: string;
    role?: string;
    status?: string;
    updateTime?: string;
    userAccount?: string;
    userName?: string;
  };

  type UserLoginRequest = {
    isAdmin?: boolean;
    password?: string;
    userAccount?: string;
  };

  type UserRegisterRequest = {
    checkPassword?: string;
    password?: string;
    userAccount?: string;
  };

  type UserUpdateRequest = {
    avatar?: string;
    email?: string;
    id?: number;
    password?: string;
    phone?: string;
    role?: string;
    status?: string;
    userAccount?: string;
    userName?: string;
  };

  type UserVO = {
    avatar?: string;
    createTime?: string;
    email?: string;
    id?: number;
    phone?: string;
    role?: string;
    status?: string;
    updateTime?: string;
    userAccount?: string;
    userName?: string;
  };

  type PetAddRequest = {
    name?: string;
    breedId?: number;
    age?: number;
    gender?: number;
    avatar?: string;
    description?: string;
    photos?: string[];
  };

  type PetUpdateRequest = {
    id?: number;
    name?: string;
    breedId?: number;
    age?: number;
    gender?: number;
    avatar?: string;
    description?: string;
    photos?: string[];
  };

  type PetQueryRequest = {
    current?: number;
    pageSize?: number;
    name?: string;
    breedId?: number;
    userId?: number;
    status?: string;
    gender?: number;
    searchText?: string;
  };

  type PetReviewRequest = {
    id?: number;
    status?: string;
    reviewMessage?: string;
  };

  type PetVO = {
    id?: number;
    userId?: number;
    name?: string;
    breedId?: number;
    breedName?: string;
    category?: string;
    age?: number;
    gender?: number;
    genderText?: string;
    avatar?: string;
    description?: string;
    photos?: string[];
    status?: string;
    statusText?: string;
    views?: number;
    user?: UserVO;
    createTime?: string;
    updateTime?: string;
  };

  type PagePetVO = {
    current?: number;
    pages?: number;
    records?: PetVO[];
    size?: number;
    total?: number;
  };
}
