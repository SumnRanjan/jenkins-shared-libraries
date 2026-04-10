def call(String branch , String url){
  echo 'This is cloning the code'
  git branch: "${branch}", url: "${url}"
  echo 'Code cloning successful'
}
